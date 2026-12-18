package com.itheima.mapper;

import com.itheima.pojo.Student;
import com.itheima.pojo.StudentDegreeData;
import com.itheima.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

   //统计在这个id下的学生人数
   //每个学生都有一个,clazz_id和和班级的id相互联系(这个学生是几班的)
   //然后我们根据班级id就可以去知道班级有多少人数
     @Select("select count(*)  from student where clazz_id=#{id}")
    Integer countByClazzId(Integer id);


    /**
     * 1.分页查询
     */
    //先去正常根据条件查询,到时候利用PageHelper去自动统计
    List<Student> page(StudentQueryParam studentQueryParam);


    /**
     * 2.增加学员
     * @param student
     */
    @Insert("insert into  student(name, no, gender, phone, id_card," +
            " is_college, address, degree, graduation_date," +
            " clazz_id, create_time, update_time) values( #{name},#{no},#{gender},#{phone},#{idCard},#{isCollege},#{address},#{degree}," +
            "#{graduationDate},#{clazzId},#{createTime},#{updateTime})")
    void post(Student student);


    /**
     * 根据Id去查学员(就是先去查询回显)
      * @param id
     * @return
     */
    @Select("select  * from  student where id=#{id}")
    Student selectByID(Integer id);


 /**
  * 更新学生的信息
  * @param student
  */
 @Update("update student set name=#{name},no=#{no},gender=#{gender},phone=#{phone},degree=#{degree}," +
         "id_card=#{idCard},is_college=#{isCollege},address=#{address},graduation_date=#{graduationDate},violation_count=#{violationCount}" +
         ",violation_score=#{violationScore},clazz_id=#{clazzId} ,student.update_time=now() where id=#{id}")
 void updateStu(Student student);

//DELETE 是 "整行端走"：行要么留要么删，没有 "删半行" 的操作，没有挑列这个环节，自然没地方放 *
//如果后面没有where去限制就代表会全部删除
    void deleteById(Integer[] ids);

    /**
     * 违纪信息去登记
     * @param id
     * @param s
     */
    @Update("update student set student.violation_count=student.violation_count+1," +
            "student.violation_score=violation_score+#{s} where id =#{id}")
    void violationById(Integer id, Integer s);


    //统计每个课程和其对应职位人数(要用集合封装起来)
    List<Map<String, Object>> getstudentCountData();


    //统计学员学历信息
    StudentDegreeData[] getStudentDegreeData();
}
