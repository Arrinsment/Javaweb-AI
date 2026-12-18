package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
      private StudentMapper studentMapper;
    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {


      //-------------------------1.去分页查询------------------------
         //然后这里去使用PageHelper去完成分页
         //先去获取前端传的页码和数据数
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());

        //然后正常根据范围去筛选,pageHelp会自动去帮忙分页,和统计总数那些
        List<Student> studentList = studentMapper.page(studentQueryParam);

        //现在的List的数据其实就是已经根据前端传来页码和数据数去分好数据了,但我们为了去获取总数还是要去
        //转化成Page的格式,因为Page是继承于list,然后获取总数是Page独有的方法
        //注意是Page继承了List
        Page<Student> page1 = (Page<Student>) studentList;

        return new PageResult<Student>(page1.getTotal(),page1.getResult()) ;

    }

    //-------------------------2.增加学员--------------------
    @Override
    public void post(Student student) {
        LocalDateTime ld=LocalDateTime.now();
        student.setCreateTime(ld);
        student.setUpdateTime(ld);
        studentMapper.post(student);
    }


    //---------------------3.根据Id去查询学员---------------
    @Override
    public Student selecetByID(Integer id) {
          Student  student=studentMapper.selectByID(id);
        return  student;
    }
    //---------------------4.更新学生信息----------------

    @Override
    public void updateStu(Student student) {
        LocalDateTime ld=LocalDateTime.now();
        student.setUpdateTime(ld);
        studentMapper.updateStu(student);
    }

    //----------------5.删除学员信息-------------
    @Override
    public void deleteById(Integer[] id) {
                  studentMapper.deleteById(id);
    }

    //--------------6.学员的违纪处理---------------
    @Override
    public void violationById(Integer id, Integer s) {
                  studentMapper.violationById(id,s);
    }


}
