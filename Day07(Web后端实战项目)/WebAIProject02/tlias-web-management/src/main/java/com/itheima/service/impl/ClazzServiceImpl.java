package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.exception.BusinessException;
import com.itheima.mapper.ClazzMapper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;

    @Autowired
    private StudentMapper student;

    /**
     *  基于PageHelper去实现分页查询
     *  //比如前端传来了页数,和每页展示的数据(3页,数据数是10条)
     *  //但作为后端的我们来说,这个页数真的感觉,没有什么卵用,因为我们只关心,起始索引
     *  //起始索引=(页数-1)*数据数
     */

    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {

        //想办法去获取前端传来的页数,和数据数
        //利用PageHelper.startPage(页码,数据数)
        PageHelper.startPage(clazzQueryParam.getPage(),clazzQueryParam.getPageSize());

        //这里额外补充一点就是PageHelper这个插件,干的事情永远都是无脑的那种
        //比如这里也是一样的,你要先去有这种思维逻辑,我要先根据前端传来的名字,开始或者结束日期去做个筛选得到正确的数据后,然后才是利用PageHelper()在最后去分页,得到总数据,
        //当然这种思维方式,只有你自己独立根据需求和接口设计你才意识到,就是思维逻辑也要慢慢去积累

        //大概流程是这样：
        //1. PageHelper.startPage(page, pageSize) → 往当前线程（ThreadLocal）存了分页参数，做标记

        //2. 执行 empMapper.list(empQueryParam)(这条sql语句就是我们正常写的带范围的筛选语句)
        //     → 触发 MyBatis 的拦截器
        //   - 拦截器拿到你这条带筛选条件的 SQL
        //   - 自动生成 count 查询拿到总数
        //   - 改写原 SQL，加上 limit，拿到当前页数据
        //   - 把总数、分页数据一起放进一个 `Page` 对象里，再返回
        //3. 这个方法返回的 `List<Emp>,本质上是 Page 类型（Page 继承了 List,所以你可以强转 Page<Emp>
        //然后你想嘛,这个查询到的(分页查询到的范围数据),应该是一个个的Clazz对象(一条数据),那我肯定也要去List<Clzz>这种集合去接收
        //然后这个Page集合恰好又去继承了这个List,当我的list集合强转为,page后,就可以去访问他独特的p.getTotal()(获取总数)和p.getResult()(就是我们保存在List<Emp>中分页查询的元素)


        //4.然后拿p.getTotal()(获取总数)、p.getResult()(满足分页查询条件后的一个个Clazz对象)，封装成你项目统一的 PageResult

             //封装的已经是分页查询好的数据了,有人问,为什么没有getTotal呢?因为那是Page独有的方法,你必须先去把List<E>强转为Page<E>
             //下面的clazzList 和 p.getResult()其实是一样的都是分页查询好的一个个clazz对象

             List<Clazz> clazzList=clazzMapper.list(clazzQueryParam);


        //注意：班级状态，显示为：未开班、已结课、在读中 这三种。
             //如果：
             //- 当前时间 > 结课时间：状态未 "已结课"。
             //- 当前时间 < 开课时间：状态未 "未开班"。
             //- 否则，就是 "在读中"。


        //现在来看这个问题,就是任何判断,逻辑相关的问题都在业务层去完成,数据库就只是完成CRUD
        LocalDate now=LocalDate.now();
        for (Clazz clazz : clazzList) {
            if(now.isBefore(clazz.getBeginDate())){
                clazz.setStatus("未开班");
            }
            else  if(now.isAfter(clazz.getEndDate())){
                clazz.setStatus("已结课");
            }
            else  {
                clazz.setStatus("在读中");
            }
        }

        Page<Clazz> p = (Page<Clazz>) clazzList;

        return new PageResult<Clazz>(p.getTotal(),p.getResult());

    }


    /**
     * 添加班级
     */
    @Override
    public void save(Clazz clazz) {
        LocalDateTime ld=LocalDateTime.now();
        clazz.setCreateTime(ld);
        clazz.setUpdateTime(ld);
        clazzMapper.save(clazz);
    }

    /**
     * 根据ID查询
     * @param id
     * @return
     */
    @Override
    public Clazz getInfo(Integer id) {
          Clazz clazz=clazzMapper.getInfo(id);
        return clazz ;
    }

    /**
     * 根据ID去更新信息
     * @param clazz
     */
    @Override
    public void update(Clazz clazz) {
        LocalDateTime ldt= LocalDateTime.now();
        clazz.setUpdateTime(ldt);
        clazzMapper.update( clazz);
    }

    /**
     * 根据ID去删除信息
     * @param id
     *
     */
    @Override
    public void delete(Integer id) {

        //他这里要去删除之前要看看班级下面有没有学员,如果有学员
        //并提示错误信息："对不起, 该班级下有学生, 不能直接删除"

        //1.去统计具体的学员数量
           Integer  res= student.countByClazzId(id);
           if(res>0) {
               //这里和之前javaSE的异常一样,当抛了异常后,后面的代码就都不会去执行了
              throw  new BusinessException("对不起, 该班级下有学生, 不能直接删除");
              //然后这个异常,会被全局异常处理器捕捉到(见GlobalExceptionHandler,那个类)
               //然后返回消息给前端,如果没有这个全局异常类前端什么都看不到的
           }
          clazzMapper.delete(id);
    }


    @Override
    public List<Clazz> selecet() {
     List<Clazz> clazz=clazzMapper.select();
     return  clazz;
    }


}

