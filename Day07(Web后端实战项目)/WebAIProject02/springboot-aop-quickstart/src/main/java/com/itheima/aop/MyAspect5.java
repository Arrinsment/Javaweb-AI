package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class MyAspect5 {

    //- execution 主要根据方法的返回值、包名、类名、方法名、方法参数等信息来匹配，语法为：
    //execution(访问修饰符?  返回值  包名.类名.?方法名(方法参数) throws 异常?)
    //比如：execution(public void com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))
    //- 其中带 ? 的表示可以省略的部分
    //  1. 访问修饰符：可省略（比如：public、protected）
    //  2. 包名。类名：可省略
    //  3. throws 异常：可省略（注意是方法上声明抛出的异常，不是实际抛出的异常）
    //- 可以使用通配符描述切入点


            //前置通知
    // @Before("execution(public void com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
//@Before("execution(void com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
//@Before("execution(void delete(java.lang.Integer))") //包名.类名 强烈不建议省略
//@Before("execution(* com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
//@Before("execution(* com.*.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
//@Before("execution(* com.itheima.service.impl.*.delete(java.lang.Integer))")
//@Before("execution(* com.itheima.service.impl.*.*(java.lang.Integer))")
//@Before("execution(* com.itheima.service.impl.*.*(*))")
//@Before("execution(* com.itheima.service.impl.*.del*(*))")
//@Before("execution(* com.itheima.service.impl.*.*e(*))")
//@Before("execution(* com..service.impl.DeptServiceImpl.*(..))")
//@Before("execution(* com.itheima.service.*.*(..))")



    //1. execution 切入点表达式的完整语法？
    //   - execution (访问修饰符？返回值 包名。类名.? 方法名 (方法参数) throws 异常？)
    //2. 通配符有哪些？
    //a. `*`：单个独立的任意符号
    //b. `..`：多个连续的任意符号
    //3. 书写建议
    //a. 所有业务**方法名在命名时尽量规范**，方便切入点表达式快速匹配。如：findXxx，updateXxx。
    //b. 描述切入点方法通常**基于接口描述**，而不是直接描述实现类，增强拓展性。
    //c. 在满足业务需要的前提下，**尽量缩小切入点的匹配范围**。如：包名尽量不使用 `..`，使用 `*` 匹配单个包。


    @Before("@annotation(com.itheima.anno.LogOperation)")
    public void before(){
        log.info("MyAspect4 -> before ...");
    }


    //后置通知
    @After("execution(* com.itheima.service.impl..*(..))")
    public void after(){
        log.info("MyAspect4 -> after ...");
    }
}
