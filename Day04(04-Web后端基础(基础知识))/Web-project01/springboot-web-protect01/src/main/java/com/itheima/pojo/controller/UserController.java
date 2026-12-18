package com.itheima.pojo.controller;

import com.itheima.pojo.User;
import com.itheima.pojo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//目的是去接收前端发来的请求
//用户信息Controller
//这里有不懂的可以去看看我写的笔记的文件夹

@RestController
public class UserController  {

   /* //方式一:属性注入
    @Autowired
    private UserService u;//=new UserServiceImpl();
   */


    /*//方式二: 构造器注入
    private final UserService u;

    @Autowired //如果当前类中只存在一个构造函数, @Autowired可以省略
    public UserController(UserService userService) {
        this.u = userService;
    }*/


    //方式三:setter注入
    private  UserService u;
    //这里不能用final方法去修饰,final要求因为构造方法跑完那刻,必须已经赋值完毕,而这里的构造方法为空( java会自动偷偷加上无参空构造(public UserController(){})
    //与方式二做个区分
    @Autowired
    public void setU(UserService u) {
        this.u = u;
    }




    @RequestMapping("/list")
    //返回给前端的是个json数据也就是一个字符串的数据
    public List<User> list() {

       /* //1.加载并读取文件
        InputStream in = this.getClass().getClassLoader().getResourceAsStream("user.txt");
        ArrayList<String> lines = IoUtil.readLines(in, StandardCharsets.UTF_8, new ArrayList<>());

        //2.解析数据，封装成对象 --> 集合
        List<User> userList = lines.stream().map(line -> {//这里其实不叫line也可以,就是代表lambda的一个局部变量
            String[] parts = line.split(",");
            Integer id = Integer.parseInt(parts[0]);
            String username = parts[1];
            String password = parts[2];
            String name = parts[3];
            Integer age = Integer.parseInt(parts[4]);
            LocalDateTime updateTime = LocalDateTime.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));


            return new User(id, username, password, name, age, updateTime);
        }).collect(Collectors.toList());*/


        //1. map
        //属于 Stream 流的方法：转换
        //把流里的每一个元素，一对一变成另一种东西。
        //你这里：`String行数据 → User对象
        //.map(line -> { return new User(...); })
        //输入一个 line，输出一个 User，元素数量不变。

        //2. collect
        //Stream 的终止方法：收集
        //流处理完之后，把流里的结果收拢，变成集合、字符串等容器。
        //流本身不能直接拿来用，必须 collect 收集。

        // 3. Collectors
        //是一个工具类，里面提供各种收集方案（静态方法）
        //`Collectors.toList() 就是其中一个方案：把流里面的元素收集成 List 集合。

        //比较基础的写法:
        //List<User> userList = new ArrayList<>();
        //for (String line : lines) {
        //    String[] parts = line.split(",");
        //    Integer id = Integer.parseInt(parts[0]);
        //    String username = parts[1];
        //    String password = parts[2];
        //    String name = parts[3];
        //    Integer age = Integer.parseInt(parts[4]);
        //    LocalDateTime updateTime = LocalDateTime.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        //    User user = new User(id, username, password, name, age, updateTime);
        //    userList.add(user);

        //3.响应数据
        //return JSONUtil.toJsonStr(userList, JSONConfig.create().setDateFormat("yyyy-MM-dd HH:mm:ss"));
       // return userList.toString();


         //1.调用UserService,获取数据
        List<User> all = u.findAll();

           return  all;

    }

}
