package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;

public interface StudentService {

        PageResult<Student> page(StudentQueryParam studentQueryParam);

    void post(Student student);


    Student selecetByID(Integer id);

    void updateStu(Student student);

    void deleteById(Integer []id);

    void violationById(Integer id, Integer s);
}
