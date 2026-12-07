package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


//层架构职责（查询部门需求）
//1.- Controller
//  1. 接收请求
//  2. 调用 Service 层
//  3. 响应结果

//2.- Service
//调用 Mapper 接口方法

//3.- Mapper
//SQL：`select * from dept order by update_time desc;`
//流程：浏览器 → Controller → Service → Mapper → 数据库


@RestController
public class DeptController {

    //这里要严格按照接口文档来
    //请求路径：/depts
    //请求方式：GET
    //接口描述：该接口用于部门列表数据查询

    @Autowired
    //这里还是和之前一样要用的话直接从IOC容器里面去获取bean对象,还是不要自己去手动new
    private DeptService deptService;

    //这里是把@RequsetMapping 后面的第二个参数加了一个method = RequestMethod.GET
    //告诉前端,就是请求方式必须是GET这种请求,如果是PUT,POST,DELETE,则会返回错误的消息

    //请求方式返回的不同的数字
    //- `2xx`：成功（200 最常见，正常拿到数据）
    //- `3xx`：重定向，叫你换个地址去访问
    //- `4xx`：客户端这边的问题（你发的请求不对，Apifox / 前端的锅）
    //- `5xx`：服务器这边的问题（后端程序出问题了）

    //@RequestMapping(value = "/depts",method = RequestMethod.GET)
    //这里如果觉得上面的注解过于繁琐,可以去用下面的注解,就是@GetMapping("/depts"),直接限制请求方式为GET


    //--------------------------1.查询部门-------------------------------
   @GetMapping("/depts")
   public Result list() {

          System.out.println("查询全部的部门数据");
          List<Dept> deptList= deptService.findAll();

          //成功的话就把这个集合数据

          //额外补充一个小tips,如果左键+Ctrl就是进入到里面
          return Result.success(deptList);
   }

   //-------------------------2.删除部门--------------------------------


    //方式一:基于HttpServletRequest 获取请求参数

    //- 前端发来一封 HTTP 信（请求）
    //- Spring 框架自动帮你把这封信打包成一个 `HttpServletRequest` 对象
    //- 你拿到这个对象，就可以随便读里面的东西：参数、请求头、请求方式、访问地址、客户端 IP 等等
    //拆分一下：
    //- `http://localhost:8080`：协议 + 主机 + 端口
    //- `/depts`：请求路径（URI）
    //- `id=5`：查询参数（query 参数）
    //`HttpServletRequest` 里面对应的方法，就是拿这些内容：
    //- `request.getRequestURI()` → `/depts`，拿到路径
    //- `request.getParameter("id")` → `"5"`，拿到 URL 后面 `?` 后面的参数
    //- `request.getRequestURL()` → 完整的 `http://localhost:8080/depts`
    //- `request.getMethod()` → `DELETE`，拿到请求方式
    //注意以上返回的都是字符串的格式
   /* @DeleteMapping("/depts")
    public Result delete(HttpServletRequest request){

        String idStr = request.getParameter("id");
        int id=Integer.parseInt(idStr);
        System.out.println("根据ID删除部门"+id);

        return  Result.success();
    }
*/


    //方式二:利用@RequestParam
    //这个@RequestParam,当你往里面绑定了一个"id"后,他会自动的把
    //http://localhost:8080/depts?id=1 这个id=后面的1,放在deptId里面
    //然后注意这个@RequestParam,一旦你声明了这个注解,那么该参数声明的时候必须去传入,比如下面的"id"
    //如果你不去传递,默认会去报错,默认required为true
    //如果你不想去传入,在id的后面加个required = false即可
    /*@DeleteMapping("/depts")
    public Result delete(@RequestParam(value = "id",required = false) Integer deptId){

        System.out.println("根据ID删除部门"+deptId);

        return  Result.success();
    }*/

    //方式三,前端传来的方法名和服务端请求方法名完全一致,完全是相同那么就可以把这里的@Request完全去省略
    //然后也是自动在id的后面加个required = false,你传不传id都无所谓,如果不传就返回null

    @DeleteMapping("/depts")
    public Result delete(Integer id){

        System.out.println("根据ID删除部门"+id);
        deptService.deleteById(id);
        return  Result.success();
    }


}

