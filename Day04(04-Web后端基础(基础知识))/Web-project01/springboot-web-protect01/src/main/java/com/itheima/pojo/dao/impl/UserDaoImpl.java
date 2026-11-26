package com.itheima.pojo.dao.impl;

import cn.hutool.core.io.IoUtil;
import com.itheima.pojo.dao.UserDao;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;



@Component
public class UserDaoImpl implements UserDao {

     //------------------------------>三层架构<-------------------------------
     //这个Dao去进行 数据访问 的处理

    //impl.DaoImpl 这个带Impl后缀的指的是个实现类,  impl. 指的是个包
    //1. Java 里接口和它的实现类是什么关系
    //2. 一句话结论：接口定规矩，实现类照着规矩写具体代码

    // 额外说句:这里的 DAO 全称 Data Access Object
    // Data 数据，Access 访问，Object 对象，就是访问数据的对象


    @Override
    public List<String> findAll() {

        //1.加载并读取文件

        InputStream in = this.getClass().getClassLoader().getResourceAsStream("user.txt");//1
        //这里是为了项目的复用性,于是我们这里是去用了,1这种形式
        //简单说,就是不随,你在D盘还是在C盘而改变那种,只要在同一个包下都可以去用
        //1. this.getClass()`： 拿到当前 UserController 类的字节码对象
        //2. getClassLoader()`：拿到类加载器
        //3. getResourceAsStream("user.txt")`：去路径 classpath 根目录找 user.txt，把文件变成输入流 InputStream


        ArrayList<String> lines = IoUtil.readLines(in, StandardCharsets.UTF_8, new ArrayList<>());

        //   IoUtil ：Hutool 工具类
        //-  readLines(输入流, 编码, 存放集合) ：  一行一行读取文件里所有内容
        //-  StandardCharsets.UTF_8 ：指定用 UTF-8 编码读取，防止中文乱码
        //- 读取出来每一行文本，作为一个 String，放进  new ArrayList<>()集合
        //> 执行完这一行，lines里面每一个元素，就对应 user.txt 里的一行文字。

        return lines;
    }


}
