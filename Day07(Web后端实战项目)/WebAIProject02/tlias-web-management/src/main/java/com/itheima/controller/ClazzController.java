package com.itheima.controller;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {

    @Autowired
    private ClazzService clazzService;
    //-------------班级列表数据的条件分页查询-------------
    //请求数据样例:/clazzs?name=java&begin=2023-01-01&end=2023-06-30&page=1&pageSize=5
    //参数格式：application/json


    //怎么说呢,这个过程,第一次面对一个需求大家第一次接触,都难,
    //但问题是看你是选择面对,分析问题,把一个难的问题,拆成很小的部分去解决,还是逃避


    //1.前端发来的数据肯定要去接收
    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam){
        //站在现在的角度往回看,这个PageResult<>这个泛型是不是很不错
        //因为你有员工,班级,不同的,你直接传入不同的即可
       PageResult<Clazz>pageResult= clazzService.page(clazzQueryParam);
         return  Result.success(pageResult);
    }


}
