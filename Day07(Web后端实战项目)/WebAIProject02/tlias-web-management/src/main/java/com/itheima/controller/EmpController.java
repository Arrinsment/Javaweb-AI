package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController

//公共路径前缀全部提出来
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;

  /*  @GetMapping
    //这里还要按照接口文档要求去给page和pageSize去设置一个默认值
    //这里要去用到一个注解@RequestParam(defaultValue= ),

    public Result page(@RequestParam(defaultValue = "1")Integer page,
                       @RequestParam(defaultValue = "10")Integer pageSize,
                       String name, Integer gender , @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end ){

        log.info("分页查询: {},{},{},{},{},{}",page,pageSize,name,gender,begin,end);

     //他这里实际上是一个很聪明的方法,不是我们要去返回2个数据吗?
     //一个是总的数据数,一个是根据要查页码和每页要查的记录数
     //然后我把这2个数据直接封装到一个对象中,然后把这个对象返回给前端
     PageResult<Emp> pageResults= empService.page(page,pageSize,name,gender,begin,end);

     return  Result.success(pageResults);
    }
*/

  @GetMapping
  //这里还要按照接口文档要求去给page和pageSize去设置一个默认值
  //这里要去用到一个注解@RequestParam(defaultValue= ),

  //这里我们没有去new 对象,是因为SpringMvc 自动帮我们new 好,然后把那些放进我们创建的这个类中
  public Result page(EmpQueryParam empQueryParam){

      log.info("分页查询: {}",empQueryParam);

      //他这里实际上是一个很聪明的方法,不是我们要去返回2个数据吗?
      //一个是总的数据数,一个是根据要查页码和每页要查的记录数
      //然后我把这2个数据直接封装到一个对象中,然后把这个对象返回给前端
      PageResult<Emp> pageResults= empService.page(empQueryParam);

      return  Result.success(pageResults);
  }


  //---------------------------新增员工----------------------------

    @PostMapping
    public Result  save(@RequestBody Emp emp ){
        log.info("新增员工: {}",emp);
        empService.save(emp);
        return  Result.success();

    }


}
