package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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



//公共路径前缀必须放在【类声明的上面】,才是类级注解,对类里所有方法生效
//如果写在类体内部、某个方法上方,它就只属于那个方法,起不到前缀作用
@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {

    //这是日志类必须要去写的规定,当然也可以在类上面加个@slf4j
   // private  static final Logger log= LoggerFactory.getLogger(DeptController.class);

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


    //额外的去说几句,就是因为下面这里的 @GetMapping, @DeleteMapping......
    //都有一个"/depts",重复的在最前面,所以把 @RequestMapping("/depts") 提到了类上面(见类声明处)
    //下面的方法就都不用再写 "/depts" 了

    //--------------------------1.查询部门-------------------------------

   @GetMapping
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
    //如果你不去传递,默认会去报错,因为默认required为true
    //如果你 不确定 是否要去传入,在注解里面加个required = false即可(就是)可传可不传,不传也不会报错,但是如果Required =true,不传一定报错)
    //required=false时不传不报错,只是deptId=null,

    /*
    public Result delete(@RequestParam(value = "id",required = false) Integer deptId){

        System.out.println("根据ID删除部门"+deptId);

        return  Result.success();
    }*/

    //方式三,前端传来的方法名和服务端请求方法名完全一致,完全是相同那么就可以把这里的@RequestParam完全去省略
    //然后也是自动在id的后面加个required = false,你传不传id都无所谓,只不过你不传就返回null

    @DeleteMapping
    //@DeleteMapping("/depts")
    public Result delete(Integer id){

        System.out.println("根据ID删除部门"+id);
        log.info("根据ID删除部门: {}",id);//这里的id会自动把前面的 {}给自动替换掉
        deptService.deleteById(id);
        return  Result.success();
    }

//这里额外说句 哪怕你这里写的名字和前端传来的URL的地址都相同(这里都是 id ),还是建议都去加上@RequestParam,比如下面

/*public Result delete(@RequestParam Integer id){

    System.out.println("根据ID删除部门"+id);
    log.info("根据ID删除部门: {}",id);//这里的id会自动把前面的 {}给自动替换掉
    deptService.deleteById(id);
    return  Result.success();
}*/


    //-------------------------3.新增部门------------------------------------

    //1.3.2 请求参数
    //格式：application/json
    //请求参数样例：
    //{
    //    "name": "教研部"
    //}
    @PostMapping
    //@PostMapping("/depts")

    //这里详细讲讲这个@RequestBody,这个新增部门,他的请求参数的格式,是一个json格式的数据
    //然后这个@RequestBody就会自动把这个json数据拆开,然后放在,比如这个样例的"name":"教研部",用dept去接收后放在Dept里面
    //当然前提是你这个Dept里面的得有name这个属性,然后ctrl+左键进入到这个Dept后发现 private String name,有这么一行,就是有这个属性的

    //这里的@RequestBody实际上干了,2件事情
    //1,new对象,起了一个名字叫dept(Dept dept=new Dept())
    //2.把joson格式的数据的拆开放在dept里面去("name":"教研部,这里的"教研部"),前提是Dept得有这个name

    public  Result add(@RequestBody Dept dept){
        log.info("新增部门: {}",dept);
        System.out.println("新增部门"+dept);
        //注意:要用注入的对象 deptService(小写开头)调用,而不是接口名 DeptService
        //接口名.方法() 是静态调用写法,add 是实例方法,必须拿对象来调
        deptService.add(dept);
        return  Result.success();
    }

   //-----------------------4.根据ID查询部门-----------------------------

    /*
   @GetMapping("/depts/{id}"),路径参数的格式
   //这里实际上是路径参数:
   /depts/5 → 值长在路径里→路径参数,用{id}占位+ 用这个@PathVariable接后,SpringMVC会自动把id拿出来给depId

   //然后向我们之前这种depts?id=5,就是之间用@RequestParam去接
   /depts?id=5` → 值挂在？后面 → 查询参数，用@RequestParam去接

    //这个注解@PathVariable,会根据里面放入的形参名字,自动去上面的/depts/{id}的{id}去找到id然后赋值给deptId,
   public Result getInfo(@PathVariable("id")Integer deptId){
       System.out.println("根据ID去查询部门 :"+deptId);
       return  Result.success();
   }*/

    //上面的这种写法还有一个简写的形式,就是如果Integer 后面的名字是id,就是和@GetMapping("/depts/{id}"),/depts/{id}的id一样
    //其实@PathVariable后面的("id")可以省略

    //@GetMapping("/depts/{id}")
    @GetMapping("/{id}")
    //这个注解@PathVariable,会根据里面放入的形参名字,自动去上面的/depts/{id}的{id}去找到id然后赋值给deptId,
    public Result getInfo(@PathVariable Integer id) {
        log.info("根据ID去查询部门 :{}",id );
        System.out.println("根据ID去查询部门 :" + id);
            Dept dept =  deptService.getById(id);
        return Result.success(dept);
    }


   //-----------------  ---5.根据ID修改数据------------------------------

    //@PutMapping("/depts")
    @PutMapping
    //这里前端的请求参数的格式是application/json的格式
    //还是老办法利用@RequestBody的方式把json格式解析到一个(Dept)对象中
    public Result update(@RequestBody Dept dept){

        log.info("根据部门去修改数据: {}",dept);
        deptService.update(dept);
        //为什么增删改不用给前端返回额外的数据,如果不返回,前端要怎么去拿到json格式去渲染呢?
        //这里前端自己默认是去重新去调用了一个查的操作,重新从数据库拿到数据渲染在界面上面
        return  Result.success();
    }



}

