package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
//设置一个对象专门去接收前端传来的那些参数
//比如这个emps?name=张&gender=1&begin=2007-09-01&end=2022-09-01&page=1&pageSize=10

public class EmpQueryParam {

    private  Integer page=1;//页码
    private  Integer pageSize=10;//每页要展示的数据数
    private  String  name;//姓名
    private  Integer gender;//性别
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    //这个注解是 Spring Framework（Spring 核心框架） 提供的
    //作用:：Spring 用来接收前端传入(满足pattern = "yyyy-MM-dd"格式)的字符串，转成日期对象
    //值得注意的地方,就是这个Spring框架他是根据,你传入的前端数据(名字)去匹配的
    //比如,你这里是begin,他就会从前端传来的URL地址中,把begin后面的2007-09-01这个字符串,转化成
    //LocalDate对象后,赋值给 下面相同的 begin,所以说你这个类的名字必须写对

    private  LocalDate begin;//入职时间-开始时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private  LocalDate end;//入职时间-结束时间

}
