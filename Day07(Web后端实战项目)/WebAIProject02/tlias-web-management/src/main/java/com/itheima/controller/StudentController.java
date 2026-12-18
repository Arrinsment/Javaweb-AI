package com.itheima.controller;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    //1.该接口用于学员列表数据的条件分页查询
    //请求数据样例：/students?name=张三&degree=1&clazzId=2&page=1&pageSize=5
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){

        PageResult<Student> page1 = studentService.page(studentQueryParam);
       return  Result.success( page1);
    }



    //2.添加学员信息
    @PostMapping
    public Result post(@RequestBody Student student ){
                       studentService.post(student);
                       return Result.success();
    }



    //3.根据主键ID去查询学员
    @GetMapping("/{id}")
    public Result selectByID(@PathVariable Integer id){
     Student student=studentService.selecetByID(id);
     return  Result.success(student);
    }


    //4.修改学生信息
    //请求路径:/students
    //请求方式:put
    @PutMapping
    public Result updateStu(@RequestBody Student student){
                   studentService.updateStu(student);
        return  Result.success();
    }

    //5.删除学生信息
    //请求路径/students/{ids}
    //请求方式:DELETE
    //这里如果要去用注解路径参数名要一致,不然就去用Param去取个别名
    @DeleteMapping("/{ids}")
    public Result deleteById(@PathVariable("ids") Integer[] id){
        studentService.deleteById(id);
        return  Result.success();
    }


    //6.违纪处理
    //请求路径：/students/violation/{id}/{score}
    //请求方式：PUT
    //接口描述：该接口用于修改学员的数据信息
    @PutMapping("/violation/{id}/{score}")
    //对于路径参数也是可以往注解里面去写名字的比如@PathVariable(方法名).类似于Mybatis框架的@Param()
    public  Result violationByID(@PathVariable("id") Integer id,@PathVariable("score") Integer score){
        studentService.violationById(id,score);
        return  Result.success();
    }




}
