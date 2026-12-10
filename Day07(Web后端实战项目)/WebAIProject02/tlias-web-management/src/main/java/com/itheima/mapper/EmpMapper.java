package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;

/**
 *  员工信息
 */

@Mapper
public interface EmpMapper {

  /*//------------------------------------------原始分页查询的方式------------------------------------

  //---------------- 1.查询总的记录数------------------------
    @Select("select count(*) from emp left join dept d on emp.dept_id = d.id")
    public Long count();

  //-----------------2.进行分页查询的方法--------------------
    @Select("select e.* from emp e left join dept d on  e.dept_id=d.id order by e.update_time desc limit  #{start},#{pageSize}")
    public List<Emp> list(@Param("start") Integer start,@Param("pageSize") Integer pageSize);

  //--------------------------------------------------------------------------------------------------  */




  //--------------------------------------基于papaerHelper插件的分页查询方式---------------------------------
  //就是任何与分页查询相关的代码都不用去写了,就是一个正常的查询sql语句
//  @Select("select e.* from emp e left join dept d on  e.dept_id=d.id order by e.update_time desc ")
  /*public List<Emp> list(@Param("name") String name, @Param("gender") Integer gender,*/
  /*                      @Param("begin") LocalDate begin, @Param("end") LocalDate end);*/

  //select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id
  //where e.name like '%阮%' and e.gender = 1 and e.entry_date between '2010-01-01' and '2020-01-01'
  //order by e.update_time desc ,这种多条件查询的,查询员工的名字含有阮字,然后性别为男(1),入职日期从2010-01-01到2020-01-01
  //比较复杂,就可以通过xml映射的方式去查询注解

  public List<Emp> list(EmpQueryParam empQueryParam);

  //----------------------------------------新增员工-----------------------------
  /**
   * 新增
   * @param emp
   */

//@Options(useGeneratedKeys = true, keyProperty = "id")
//作用：
// `useGeneratedKeys = true`：开启获取数据库自增主键（MySQL 自增 id）
// `keyProperty = "id"`：把拿到的主键值，回填到入参对象(这里是emp里面)的 id 属性上

  @Options(useGeneratedKeys = true, keyProperty = "id")
  @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)"
          +" values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
  void insert(Emp emp);

}
