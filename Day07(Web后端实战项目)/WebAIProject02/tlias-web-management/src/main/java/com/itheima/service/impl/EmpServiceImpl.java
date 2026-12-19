package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;


    @Autowired
    private EmpLogService empLogService;

    /*//-----------------------------------原始的分页查询----------------------------------------
    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {

        //1.调用mapper接口,获取总的记录数
        Long total = empMapper.count();

        //2.调用mapper接口,获取总的结果列表
        //2.1 先去获取起始索引
        int start=(page-1)*pageSize;
        List<Emp> rows = empMapper.list(start, pageSize);


        //3.把上面的结果去封装成一个对象

        return new PageResult<Emp>(total,rows);
    }*/
    //------------------------------基于PageHelper去实现分页查询---------------------------------
    //关于PageHelper的注意事项
    //1.定义的SQL语句后面不可以加分号
    //2.PageHelper只会给紧跟他的第一个查询SQL语句进行分页操作
    //这个PageHelper的底层原理,我们不是要进行对数据库的查询码?
    //他会自动的对我们的查询语句进行一个分页改造,就是我们手写的那2条分页语句进行改造,
    //然后我们要对返回值,进行一个强转,把这些值强转为一个 (Page<Emp>)的集合,然后这个集合,就装了各种各样关于分页的数据
    //为什么这里可以强转?因为这里page继承与ArrayList,然后ArrayList继承于List,list变Page,属于大转小,要去强转

   /* @Override
    public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
       //1.设置分页参数

        PageHelper.startPage(page,pageSize);

       //2.执行查询
        List<Emp> emplist = empMapper.list(  name,  gender,  begin, end);

        //3.解析查询结果并封装
        Page<Emp> p=(Page<Emp>) emplist;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }*/

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //1.设置分页参数
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //2.执行查询
        List<Emp> emplist = empMapper.list(empQueryParam);
        //3.解析查询结果并封装
        Page<Emp> p=(Page<Emp>) emplist;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    //事务:插员工和插经历必须同时成功/同时失败,避免产生没有经历的脏员工数据
    //- 注解：`@Transactional`
    //- 作用：将当前方法交给 spring 进行事务管理，方法执行前，开启事务；成功执行完毕，提交事务；出现异常，回滚事务
    //- 位置：业务（service）层的方法上、类上、接口上
    //所谓事物就是可以同时完成的一个整体,要么同时添加成功,比如员工和员工经历的这2张表,要是一个失败,就会事物回滚,全部都一起添加失败
    //它默认是运行时的异常他才会进行事物管理,但如果是编译的时候的异常,就不一定了,比如我手动去 throw new Exception("错误异常"),就会事物管理失败(不会同时管理)
    //为了让所有异常(无论是运行时的异常还是编译时的异常)都进行事物管理,可以在@Transactional后面加上一个(rollbackFor = {Exception.class})

    public void save(Emp emp) {

        try {
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            //1.保存员工的基本信息(@Options会把自增id回填到emp.getId())
            empMapper.insert(emp);//这里已经把主键Id得到了

            //2.保存员工的工作经历信息
            List<EmpExpr> exprList = emp.getExprList();

            if(!CollectionUtils.isEmpty(exprList)){
                //把员工Id设置了
                exprList.forEach(exp->exp.setEmpId(emp.getId()));
               empExprMapper.insertBatch(exprList);

            }

        } finally {
            //记录操作日志
            EmpLog empLog= new EmpLog(null,LocalDateTime.now(),"新增员工"+emp);
            empLogService.insertLog(empLog);
        }
    }


    //还要去进行事物操作,就行下面同时去操作数据库,要么同时失败,要么同时成功
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(Integer[] ids) {

        //1.批量删除员工的基本信息
            empMapper.deleteById(ids);

        //2.批量删除员工的工作经历信息
           empExprMapper.deleteByEmpIds(ids);
    }

    //
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {

        //1.根据ID去修改员工的基本信息
         emp.setUpdateTime(LocalDateTime.now());
         empMapper.updateById(emp);

        //2.根据ID去修改员工的工作经历信息
        //2.1 先去根据ID删除员工的原有的工作经历信息
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()).toArray(new Integer[0]));

        //2.2 在去添加这个员工的新的工作经历
        List<EmpExpr> exprList = emp.getExprList();

        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(a->a.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }

    }

    @Override
    public List<Emp> selectAll() {
     List<Emp> list =  empMapper.selcetAll();
        return list;

    }

    //----------------登录------------------


    @Override
    public LoginInfo login(Emp emp) {

        //1. 调用mapper接口，根据用户名和密码查询员工信息

        Emp e=empMapper.selectByUsernameAndPassword(emp);


        //2. 判断：判断是否存在这个员工，如果存在，组装登录成功信息
        if(e != null){
            log.info("登录成功，员工信息：{}", e);

            //生成Jwt令牌


            //利用这里创建的一个令牌工具类,去生成JWT令牌
            Map<String, Object> claims=new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            String jwt = JwtUtils.generateJwt(claims);
            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), jwt );
        }
        //3. 不存在，返回null
        return null;
    }
}
