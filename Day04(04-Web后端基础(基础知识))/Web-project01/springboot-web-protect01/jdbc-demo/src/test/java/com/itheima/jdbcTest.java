package com.itheima;

import org.junit.jupiter.api.Test;
import com.itheima.pojo.User;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class jdbcTest {

    //JDBC入门程序
    //`@Test是 JUnit（单元测试工具）的注解。
    //作用:告诉 IDEA：这个方法是一个测试方法，可以单独点运行按钮执行它！
    //然后你使用这个单元测试也是要先pom.xml去引入单元依赖的


    //简单聊下什么是maven以及整个模块下到的pom.xml
    //Maven 可以看做一个搬运工，pom.xml 就是它的搬运清单。
    //搬运的内容一般是依赖`那些
    //但是有两点要分清：
    //1. 只有 Maven 项目 / 模块，才会有 pom.xml
    //如果你建普通 Java 项目（不是 Maven），就没有这个文件，自然没有 Maven 帮你下载 jar 包。
    //只要你新建 Maven 模块，IDEA 就会自动生成 pom.xml 这个清单文件。


    //2. pom.xml 里面写的 <dependency> 依赖，就是清单上写好的货物
    //Maven（搬运工）会读取这份清单：
    //- 去远程仓库找对应的 jar 包（mysql 驱动、junit 这些）
    //- 下载到本地仓库，给你的项目使用(当然本地仓库有就不下载),然后注意不是像以前一样把.jar包下载本项目中,而是maven从pom.xml清单找到后就可以直接去引用了
    //> ⚠️ 但是：有 pom.xml ≠ 自动下载
    //> 你写完依赖，必须触发 Maven 刷新（点🔄），搬运工才会开始干活去拉包；
    //> 如果你只写 xml、不刷新，Maven 不会主动去拉，IDEA 就识别不到 jar，代码爆红。
    //再结合咱们前面的例子串一遍：
    //- 新建 Maven 模块 → 自动生成 pom.xml（清单）
    //- 你在清单里写上：mysql 驱动、junit 依赖
    //- 点 Maven 刷新 → Maven 这个搬运工，按清单去网上下载这些 jar 包(如果本地没有),然后直接引用,不会拉到项目目录中
    //- 包下载好了，代码里才能使用 `@Test`、`DriverManager` 这些类



    @Test
    public void testUpdate() throws Exception{


        //-------------------------1.注册驱动-------------------------------------
        //实际上是分为2个步骤
        //1. Maven 引入 mysql 驱动依赖(在pom.xml上写了的)
        //就是把 驱动(java和mysql是不同的软件,有了这个驱动,java就可以去操控mysql) 引用 到项目里,不是下载到本项目。
        // 这一步：只是把工具放到你项目里，Java 还不知道它。

        //2. 注册驱动（`Class.forName`）
        //就是告诉 JDBC 的驱动管理器 `Driver`：有这么一个 MySQL 翻译，你记下来，等下连 MySQL 的时候用它。
        //先把 MySQL 驱动包给到 Java 项目（maven 依赖），再注册驱动，让 JDBC 知道这个驱动的存在；之后 Java 就可以通过这个驱动，发送 SQL、操控 MySQL 数据库。
        //就是让Java知道有这个驱动存在了,然后如果要去操控数据库就可以直接去用

        //具体操作:按2下Shift -->搜索Driver(驱动)-->右边勾选--然后找到类旁边的Driver,然后右键找到,Copy Reference
        Class.forName("com.mysql.cj.jdbc.Driver");//这样java就知道这个mysql驱动的存在了,然后接下来Java就可以利用这个mysql驱动去连接,操控数据库了



        //---------------------------2.获取数据库的连接--------------------

        // "jdbc:mysql://":代表要去使用jdbc程序去操控mysql数据库
        // "localhost:3306/web01":代表要去访问的是本机(localhost)的IP:127.0.0.1的ip地址,3306代表访问的是mysql的端口号,web01代表访问的web01这个Shcema
        //  localhost：就是本机 IP 127.0.0.1，代表我这台电脑(其实如果你知道别人电脑的ip,然后mysql端口号,按理说你也可以访问别人的)
        //  3306：MySQL 默认端口号
        //意思就是：把数据发给本机,交给 3306 这个端口上监听的 MySQL 服务。
        //一台电脑可以同时跑很多服务：
        //- MySQL 默认占用 3306
        //- Tomcat 默认   8080
        //- Redis 默认    6379
        //- 网页 http 默认 80


        //完整链路，一句一句对应你 JDBC 的 url：`jdbc:mysql://localhost:3306/web01`
        //1. 你的 Java 程序（客户端）：我要发请求！目标地址：本机（[localhost](https://localhost)），目标窗口：3306
        //2. 操作系统收到这个网络包：送到本机，然后看端口号 3306
        //3. 操作系统查到：哦，现在是 MySQL 程序在监听 3306
        //4. 操作系统把这个数据包转发给 MySQL
        //5. MySQL 收到你的连接请求，核对账号密码，建立连接，之后接收你的 SQL

        String url="jdbc:mysql://localhost:3306/web01";
        String username="root";//用户名
        String password="1234";//密码

        Connection connection  =  DriverManager.getConnection(url, username, password);


        //----------------------------3.获取SQL语句执行对象(Statement)-------------------
        //这里Statement n.语句,陈述的含义
        Statement statement = connection.createStatement();


        //---------------------------4.执行SQL-------------------------

        //1.执行增删改查的语句
        //- execute /ˈeksɪkjuːt/：动词，执行
        //- update /ˌʌpˈdeɪt/：动词 / 名词，更新、修改

        //合起来：executeUpdate = 执行更新(进行增删改查)
        int i = statement.executeUpdate("update user set age = 25 where id=1");
        System.out.println("SQL执行完毕影响的记录数+"+i);

        //-----------------5.释放资源-------
        statement.close();
        connection.close();

    }


    @Test
    public void testSelecct(){

        String url = "jdbc:mysql://localhost:3306/web01";
        String user1 = "root";
        String pwd = "1234";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 1. 加载驱动（mysql8可以省略）
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. 获取连接
            conn = DriverManager.getConnection(url, user1, pwd);
            // 3. 创建statement
            stmt = conn.createStatement();
            // 4. 执行SQL
            String sql = "select id,username,password,name,age from user where username = 'daqiao' and password = '123456'";

            //ResultSet（结果集对象）：ResultSet rs = statement.executeQuery ()
            //next ()：将光标从当前位置向前移动一行，并判断当前行是否为有效行，返回值为 boolean。(就是看这行有没有数据,有数据就去读返回true,没有数据就返回false,和hasnext一样)
            //true：有效行，当前行有数据
            //false：无效行，当前行没有数据
            //getXxx (...)：获取数据，可以根据列的编号获取，也可以根据列名获取（推荐）。
            rs = stmt.executeQuery(sql);

            // 5. 遍历结果集，封装User对象

            //----------------------------- 讲讲预编译 SQL-------------------------? 是占位符
            //String sql = "select * from user where username = ? and password = ?";

            //PreparedStatement pstmt = conn.prepareStatement(sql);
            //pstmt.setString(1, username);
            //pstmt.setString(2, password);

            //ResultSet rs = pstmt.executeQuery();

            //特点：
            //1. SQL 先编译好，后面传进去的参数只会当成普通文本，不会被解析成 SQL 指令，防止SQL注入；
            //2. 还能复用编译计划，性能更好；//(缓存:SQL 语法解析检查 → 优化 SQL → 编译 SQL )→ 执行 SQL,SQL语句的执行一般都要先缓存下来,下次有需求
            //就直接从缓存中去找,然后预编译就是缓存一次,多次使用,普通就是每次都要缓存一次
            //3. 以后开发里，一律不用 Statement，优先 PreparedStatement**。

            while (rs.next()) {
                // 从ResultSet取值
                Integer id = rs.getInt("id");
                String username = rs.getString("username");
                String password = rs.getString("password");
                String name = rs.getString("name");
                Integer age = rs.getInt("age");

                // 封装实体
                User user = new User(id, username, password, name, age);
                // 控制台输出
                System.out.println(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 6. 关闭资源，逆序关闭
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
