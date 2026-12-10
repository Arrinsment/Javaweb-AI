package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpExpr;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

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
    @Transactional(rollbackFor = Exception.class) //事务:插员工和插经历必须同时成功/同时失败,避免产生没有经历的脏员工数据
    public void save(Emp emp) {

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

    }
}
