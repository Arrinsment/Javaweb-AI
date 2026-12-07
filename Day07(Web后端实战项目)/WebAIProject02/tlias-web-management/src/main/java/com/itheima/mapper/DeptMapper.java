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
    //如果字段名和属性名符合驼峰命名规则，mybatis会自动通过下划线命名转换。
    //在application.yml文件中有,就是在mybaits下面配置下面这个
    // 开启下划线转驼峰映射:create_time -> createTime( #开启驼峰命名映射开关)
    //map-underscore-to-camel-case: true
    @Select("select  id, name, create_time , update_time  from  dept order by update_time desc")

    List<Dept> findAll();


    /**
     * 2.根据ID去删除部门
     */
    //这里#{}相当于?会根据你传入的不同id而发生变化
    @Delete("delete from dept where id=#{id}")
    void deleteByID(Integer id);
}
