package com.itheima.pojo.service.impl;

import com.itheima.pojo.User;
import com.itheima.pojo.dao.impl.UserDaoImpl;
import com.itheima.pojo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;


@Component  //把当前的类交给容器去管理
public class UserServiceImpl implements UserService {

    //这里lines会直接报错,因为编译器可不知道,这是你去读取的所有数据,不过没有关系
    //因为刚刚我们已经在Dao中实现了这个User这个Dao的实现类,然后我们利用接口多态的知识去获取对象即可
    //public 是公共的意思,意思是只要我在本包中导入其他类的包,那么那个类的方法我也是可以去用的/,我导入了dao的实现类的包才可以去用他的方法


    @Autowired  //这个不可以写在方法里面,然后程序运行的时候,会自动去查询该程序运行的Bean对象,并赋值给该成员变量
    UserDaoImpl userDao; // = new UserDaoImpl();
    @Override
    public List<User> findAll() {


        List<String> all = userDao.findAll();

        List<User> userList = all.stream().map(line -> {//这里其实不叫line也可以,就是代表lambda的一个局部变量
            String[] parts = line.split(",");
            Integer id = Integer.parseInt(parts[0]);
            String username = parts[1];
            String password = parts[2];
            String name = parts[3];
            Integer age = Integer.parseInt(parts[4]);
            LocalDateTime updateTime = LocalDateTime.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));


            return new User(id, username, password, name, age, updateTime);
        }).collect(Collectors.toList());

        return userList;

    }
}
