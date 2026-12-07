package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//Lombok 是 Maven 依赖，作用：编译阶段自动帮你生成代码，减少重复样板代码
//说白了,你去加上这些注解后,那些有参构造,和无参构造的代码,还有get/set方法,重写的hashCode()方法,你也不用去写了

//完整过程大概是这样:
//1. 你在 IDEA 里写 `User.java`
//2. 点运行 → IDEA 调度 `javac`(javac的主要作用是把,你写的java代码变成字节码文件(.class)文件,
// 然后这个时候,lombok插手,把@data,@ALLConstructor和@@NoArgsConstructor的相关的字节码插入,这也是为什么你看不见在你写的java代码界面,有那些get/set代码的原因)

//3. javac 编译，Lombok 注解处理器介入，生成带 get/set 的 `User.class`
//4. IDEA 再调度启动 JVM
//5. JVM 加载 class，翻译成机器码(0和1,反正是计算机可以看懂的语言)，CPU 执行程序

//1.@Data`
//等价于一次性生成：
//- getter、setter 所有属性的 get/set 方法
//- `toString()`
//- `equals()`、`hashCode()`
// 一句话：写了 @Data，你不用手动写 get、set、toString 了。

//2.@NoArgsConstructor
//这里的No:无,Args:参数,constructor:构造器
//你加了这个注解后,会自动生成无参构造
//@NoArgsConstructor 生成这个
//public User(){}

//3.@AllArgsConstructor
//这里的ALL:所有, Args:参数,constructor:构造器
//你加了这个注解后,会自动生成有参构造:
// @AllArgsConstructor 生成这个
//public User(Integer id,String username,String password,String name,Integer age){...}

//⚠️ 注意一个坑：
//很多框架（MyBatis、Spring）必须要有无参构造，否则反射实例化对象会报错！
//如果你只写全参构造、不写无参，Java 默认的无参构造会消失，所以两个经常一起加上。

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {


    //然后注意实际开发中,这里一般不去使用基本数据类型,因为基本数据类型一般是有默认值的
    //比如int 默认是0,比如一个人的id显示的是0,那我问你,他是没有还是id就是为0?
    //因此,这里选择去使用包装类,因为比如Integer,他是引用数据类型,你可以直接去对id传null
    private  Integer id;
    private  String  username;
    private  String  password;
    private  String  name;
    private  Integer age;


}