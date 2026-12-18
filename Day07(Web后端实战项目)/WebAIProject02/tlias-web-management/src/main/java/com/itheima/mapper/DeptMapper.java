package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {


    /**
     *1.查询所有的部门数据
     */

    //这里如果你这里的名字和实体类的名字不一样,就会导致封装错误,然后后端无法正确封装数据给前端
    //比如数据库的名字为create_time,然后实体类的名字却是createTime

    //方式一:
    //然后这个时候我们就可以马上去使用一个新的注解 @Result({
    //}}
    @Results({
            @Result(column = "create_time", property = "createTime"),
            @Result(column = "update_time", property = "updateTime")
    })


    //方式二:起一个别名,就是在名字有问题的那个表的字段后面去加一个新的名字,比如create_time 后面加个 createTime,
    //注意:同一个方法上不能同时存在两个生效的 @Select,MyBatis 启动时会报"conflicting annotations"直接启动失败
    //所以这里把方式二注释掉,只保留方式三(驼峰映射)
    //@Select("select  id, name, create_time creatTime, update_time updateTime from  dept order by update_time desc")


    //方式三:驼峰命名法,也是我们最推荐的
    //基本语法规则:
    //1. 驼峰命名是什么
    //- 小驼峰（Java 实体属性常用）：第一个单词小写，后面每个单词首字母大写
    //`createTime` → create（创建） + Time（时间）
    //- 大驼峰（类名用）：每个单词首字母大写：`DeptService`
    //下划线命名一般是数据库字段习惯：`create_time`。

    //如果字段名和属性名符合驼峰命名规则，mybatis会自动通过下划线命名转换。
    //在application.yml文件中有,就是在mybaits下面配置下面这个
    // 开启下划线转驼峰映射:create_time -> createTime( #开启驼峰命名映射开关)
    //map-underscore-to-camel-case: true(就是自动把create_time转化为createTime然后放在Dept里面)

    //驼峰自动转化(map-underscore-to-camel-case)只在【查询(select)结果封装】时生效:列名->属性名,方向别搞混,就是下面这里
    @Select("select  id, name, create_time , update_time  from  dept order by update_time desc")
    List<Dept> findAll();

    /**
     * 2.根据ID去删除部门
     */
    //这里#{}相当于?会根据你传入的不同id而发生变化
    @Delete("delete from dept where id=#{id}")
    void deleteByID(Integer id);


    /**
     * 3.去新增加部门
     * @param dept
     */

    //注意:insert方向【没有】自动驼峰转化!列名create_time是手写的,#{createTime}是精确按属性名去dept对象调getCreateTime()取值

    //两边对应关系是手动写的且是一一对应的:列名用下划线(数据库习惯),#{}里用驼峰(Java属性名),写#{create_time}会直接报错找不到属性

    //驼峰自动转化(map-underscore-to-camel-case)只在【查询(select)结果封装】时生效:列名->属性名,方向别搞混

    //就是这里的#{name}确实是从dept中拿出来放在里面去的,但是#{name}和前面的dept(name,)是 一一对应的关系 ,和什么驼峰映射无关的,
    //比如把values(#{createTime},#{name}, 写成这样就会一一对应,就会把#{createTime}的值给name

    @Insert("insert into  dept(name, create_time, update_time) values(#{name},#{createTime},#{updateTime} )")
    void insert(Dept dept);


    /**
     * 根据ID去查询部门
     */
    @Select("select * from dept where id=#{id}")
    Dept getByID(Integer id);

    /**
     *更新部门
     * @param dept
     */
    //注意两个易错点:1. #{updateTime}和where之间要有空格 2. 结尾不要多写括号
    @Update("update dept set name=#{name}, update_time=#{updateTime} where id=#{id}")
    void update(Dept dept);



    @Select("select  count(*) from emp where emp.dept_id=#{id}")
    Integer countEmp(Integer id);
}
