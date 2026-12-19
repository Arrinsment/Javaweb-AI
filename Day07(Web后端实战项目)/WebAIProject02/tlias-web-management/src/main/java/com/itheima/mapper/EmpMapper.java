package com.itheima.mapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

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
 //@Select("select e.* from emp e left join dept d on  e.dept_id=d.id order by e.update_time desc ")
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


  //---------------------------删除员工-------------------------
   void deleteById(Integer[] ids);

  //--------------根据id去查询员工的工作信息以及员工的工作经历信息----------
  //面对比较复杂的SQL语句,可以直接在xml文件上去定义,
  //这里是直接把光标移动到getById上面,然   后去按Alt+enter
    Emp getById(@Param("id") Integer id);



  /**
   * 根据id去更新员工的基本信息
   * @param emp
   */
  void updateById(Emp emp);


  /**
   * 统计员工职位人数
   * @return
   */
  List<Map<String,Object>> countEmpJobData();
    //MyBatis用resultType="java.util.Map"时的规则：一行 →
  //然后注意!
  //他的List集合实际上封装的是 一个个Map<>集合对象,也就是把Map集合去当作了泛型
  // pos	 num
  // 班主任	 6
  // 讲师	 12
  // 咨询师	 5
  //他的表结构大概是这种,他实际上是往每个集合中去添加了2条数据,键都是不同的
  //类似下面这种的感觉
  //HashMap<String,Object>hm=new HashMap<>();
  // hm.put("pos","班主任");
  // hm.put("num",6);

  //然后把不同的Map集合封装在List集合中

  /**
   * 统计员工性别人数
   * @return
   */

  List<Map<String, Object>> countEmpGenderData();
    /**
     * 查询所有员工
     */
    @Select("select * from  emp e  ")
     List<Emp> selcetAll();


  /**
   * 根据用户名和密码去查询员工
   * @param emp
   * @return
   */
  @Select("select id, username, name from emp where username = #{username} and password = #{password}")
  Emp selectByUsernameAndPassword(Emp emp);

}


