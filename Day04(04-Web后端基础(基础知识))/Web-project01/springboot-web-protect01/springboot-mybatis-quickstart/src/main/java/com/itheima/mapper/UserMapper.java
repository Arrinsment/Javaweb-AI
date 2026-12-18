package com.itheima.mapper;
import com.itheima.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;


//这里先去讲讲这个@Mapper这个注解,就是去标记一下下面的这个UserMapper的这个接口
//我们把他去交给MyBatis去处理,就是MyBatis去自动去生成jdbc繁琐的那套最后的user对象(我们也叫代理对象)(根据@Select()的方法不同具体的代理对象的代码也是不同的)
//然后此时自动的把他放在这个Spring的IOC容器里面.

//说白了,就是之前我们不是要去使用jdbc写很多繁琐的东西吗?
//当你使用mybatis后,这些全部都简化了,根据你写的@Select的SQL语句,
//Mybatis帮你自动从数据库中拿出数据,封装成对应的User对象
//然后自动把这个user对象放在IOC容器里面,然后你待会如果要使用,在实现的类中加上@AutoWired去Spring的IOC容器去取就行

//比如这里:
//class SpringbootMybatisQuickstartApplicationTests {
//    @Autowired
//    private UserMapper userMapper;

//    @Test
//    public  void testFindALL(){
//        List<User> userlist = userMapper.findAll();
//        userlist.forEach(u-> System.out.println(u));
//    }

//@Mapper和具体执行SQL对象的关系
//@Mapper 的作用：负责产出代理对象；
// 你还要给每一个方法配上对应的 SQL（注解方式或者 XML 文件方式），这个代理对象才知道该干什么。

@Mapper
public interface UserMapper {

    @Select("select * from user")
    public List<User>findAll();

    //下面去演示一下mybatis的增删改查操作

    //----------------------------1.删除----------------------------
    @Delete("delete from user where id=#{a}")//这里的#{},表示的预编译的一个占位符,就是没有写死的,会根据你传入进来的不同的a,id比较而发生变化
    public void deleteID(Integer a);
    //这里如果你把void改成了 Integer ,那么就会返回影响的记录数,比如你删除了一条数据,影响的记录数就是1



    //-----------------------------2.增加---------------------------
    @Insert("insert into user(username, password, name, age) values (#{username},#{password},#{name},#{age})")
   public void Insert(User user);



    //-----------------------------3.更新---------------------------
    @Update("update user set username=#{username},password=#{password},name=#{name},age=#{age} where id=#{id}")
    public void update(User user);



    //----------------------------4.查询------------------------------
    //这里要去注意一下
    //param是parameter的缩写,意思是参数的意思
    //- 如果传的是一个实体对象（User）：#{字段名} 直接去拿对象里面的属性，不需要 `@Param`；
    //- 如果是多个独立的普通参数（多个 String、Integer），不加 @Param，MyBatis 有可能分不清 #{} 对应的是哪一个，所以加上 `@Param("xxx")给参数起名字。
    //有了 `@Param`，就建立了固定映射：#{里面的名字} ↔ @Param("这里写的名字")。
    //`@Param("这里写的名字")` 必须和 #{这里的名字} 保持一致。加了这个之后他就知道从什么地方去取

    @Select("select * from user where username=#{username} and password=#{password}")
    public User findByUsernameAndpassword(@Param("username")String A,@Param("password")String B);


    //说明：基于官方骨架创建的springboot项目中，接口编译时会保留方法形参名，@Param注解可以省略（#{形参名}）。
    //@Select("select * from user where username=#{uname} and password=#{pwd}")
    //public User findByUsernameAndPassword(String uname,         String pwd);j就是上下面的2个名字要对应起来即可
    
    //都是MyBaits从里面去拿,然后放进去,比如这里是@Param("username")String A,
    //MyBaits就会发现@Param("username")的名字和#{username}的名字相同,就会从把A的数据放入到username当中

    //假如这里是普通的对象就是findByUsernameAndpassword(员工 员工名),MyBatis就自动拿出放在里面去


}

//简单先模拟一下，mybatis里面大概等价于写了这样一个类（只是模拟，不是 MyBatis 真实源码，方便你看懂）：
//MyBatis 运行时自动生成，你看不到这个文件
//public class UserMapperProxy implements UserMapper {
//    @Override
//    public List<User> findAll() {
//        // 下面这些就是 JDBC 那一套
//        // 1. 去Spring的数据源（连接池）拿数据库连接
//        Connection conn = getConnection();
//        // 2. 拿到你写在 @Select 里的 sql：select * from user
//        String sql = "select * from user";
//        PreparedStatement pstmt = conn.prepareStatement(sql);
//        // 3. 执行SQL，拿到结果集
//        ResultSet rs = pstmt.executeQuery();
//
//        List<User> list = new ArrayList<>();
//        // 4. 循环读取每一行，封装成 User 对象
//        while (rs.next()) {
//            User user = new User();
//            user.setId(rs.getInt("id"));
//            user.setName(rs.getString("name"));
//            list.add(user);
//        }
//        // 5. 关闭资源、归还连接
//        rs.close();
//        pstmt.close();
//        closeConnection(conn);
//        return list;
//    }
//- UserMapperProxy 就是我们说的**代理对象对应的实现类；
//- 它实现了你写的 `UserMapper` 接口，重写了 `findAll()`；
//- 方法里面，就是原生 JDBC 的那一堆代码；
//- 这个类是运行时动态生成的，不会出现在你的项目文件夹里，你在 IDEA 找不到这个文件。
//再串一遍：
//
//1. 你只写接口 `UserMapper`，写上 `@Select`、`@Mapper`；
//2. MyBatis 动态生成上面这种代理类；
//3. 生成出来的对象交给 Spring，放到 IOC 容器；
//4. 你 `@Autowired` 拿到这个对象，调用 `findAll()`，就会跑上面这套 JDBC 逻辑。

//- @Mapper注解：表示是mybatis中的Mapper接口
//- @Select注解：代表的就是select查询，用于书写select查询语句
//程序运行时，mybatis框架会自动生成接口的实现类对象(代理对象)，并给交Spring的IOC容器管理


//@Mapper和@Select 要相互结合,共同生成一个实现类,然后这个类会自动放在Spring IOC容器里面,并充当bean对象

