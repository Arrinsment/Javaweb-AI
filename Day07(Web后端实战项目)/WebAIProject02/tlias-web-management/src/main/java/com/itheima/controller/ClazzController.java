package com.itheima.controller;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {

    @Autowired
    private ClazzService clazzService;
    //-------------1.班级列表数据的条件分页查询-------------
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

    //---------------------2.添加班级------------------
    //请求路径 /clazzs
    //请求方式 POST

    @PostMapping
    public Result save(@RequestBody Clazz clazz){
        clazzService.save(clazz);
        return  Result.success();
    }


    //------------------3.根据ID查询--------------------
    //请求路径：/clazzs/{id},这是路径参数要去前面加上@PathVariable,
    // 这样SpringMVC才会把路径里面{id}的id,放在Integer id的id里面
    //请求方式:Get

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        Clazz clazz = clazzService.getInfo(id);
        return Result.success(clazz);
    }


    //-----------------4.修改班级的信息---------------------
    //请求路径/clazzs
    //请求方式 PUT
    @PutMapping
    public Result update(@RequestBody Clazz clazz){

        clazzService.update(clazz);
        return  Result.success();

    }


    //-------------5.删除班级的信息------------
    //请求路径:/clazzs/{id}

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){

                     clazzService.delete(id);

        return  Result.success();
    }

  //------------------6.查询所有班级-------------------

    //请求路径：/clazzs/list
    // 请求方式：GET
    //接口描述：该接口用于查询所有班级信息
    @GetMapping("/list")
    public  Result select(){

         List<Clazz>list= clazzService.selecet();
         return Result.success(list);
    }





}
