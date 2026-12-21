package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Order(8)
@Component
public class MyAspect1 {

    @Pointcut("execution(* com.itheima.service.impl.*.*(..))")
    //抽取公共的切点表达式，提高复用性
    private void pt(){}
    //前置通知 - 目标方法运行之前运行
    @Before("pt()")
    public void before(){
        log.info("before ....");
    }

    //环绕通知 - 目标方法运行之前、后运行
    //铁律1：参数必须是ProceedingJoinPoint(比JoinPoint多了proceed()放行能力)
    //铁律2：必须调用pjp.proceed()执行原方法,不调用等于把请求拦死了
    //铁律3：必须把原方法的返回值原样return回去,否则调用方拿不到结果
    //proceed()会抛Throwable,所以方法签名要throws Throwable
    @Around("pt()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        //1. 目标方法执行前的逻辑
        log.info("around before ....");

        //2. 放行:执行原始的目标方法,拿到它的返回值
        Object result = pjp.proceed();

        //3. 目标方法执行后的逻辑
        log.info("around after ....");

        //4. 原样返回原方法的结果
        return result;
    }

    //后置通知 - 目标方法运行之后运行，无论是否出现异常都会执行
    @After("pt()")
    public void after(){
        log.info("after ....");
    }

    //返回后通知 - 目标方法运行之后运行，如果出现异常不会运行
    @AfterReturning("pt()")
    public void afterReturning(){
        log.info("afterReturning ....");
    }

    //异常后通知 - 目标方法运行之后运行，只有出现异常才会运行
    @AfterThrowing("pt()")
    public void afterThrowing(){
        log.info("afterThrowing ....");
    }


    //- 连接点（JoinPoint）：所有 “可以被插代码的位置”。Spring AOP 里就是每一个方法——`list()`、`save()`、`delete()` 都算。理解为 “候选名单”，人人都能被拦。
    //- 切入点（PointCut）：从候选名单里真正挑中要拦的那批。就是你写的 `execution( com.itheima.service.impl..(..))`—— 只挑 impl 包下的方法。一句话：连接点是 “能拦谁”，切入点是 “要拦谁”。
    //- 通知（Advice）：拦下来之后具体干的那段事 + 干的时机。就是你 `MyAspect1` 里的 `before()`、`around()` 那些方法 —— 打印日志是 “干的事”，@Before/@Around 是 “时机”。
    //- 切面（Aspect）：切入点 + 通知打包在一起的整个类。就是你的 `MyAspect1` 本身：它既写了 “拦谁”（execution 表达式），又写了 “干什么”（五个方法），所以它叫切面，标 `@Aspect`。
    //- 目标对象（Target）：被拦的那个真身。就是 `DeptServiceImpl`—— 替身（代理）在外面跑通知，它是里面真正干活的原对象。
    //串成一句话记：切面（MyAspect1）里定义了切入点（拦 impl 包的方法）和通知（前后打日志），织到目标对象（DeptServiceImpl）的方法（连接点）上。


    //1. 常见的通知类型有哪些？分别在什么时候执行
    //a. @Before（前置通知）
    //b. @After（后置通知）
    //c. @Around（环绕通知，重点）
    //d. @AfterReturning（返回后通知）
    //e. @AfterThrowing（异常后通知）
    //2. @PointCut 注解的作用是什么？
    //   - 抽取公共的切点表达式，提高复用性


    //通知顺序
    //- 当有多个切面的切入点都匹配到了目标方法，目标方法运行时，多个通知方法都会被执行
    //- 执行顺序：
    //  - 不同切面类中，默认按照切面类的类名字母排序：
    //    - 目标方法前的通知方法：字母排名靠前的先执行
    //    - 目标方法后的通知方法：字母排名靠前的后执行
    //  -   用@Order (数字) 加在切面类上来控制顺序
    //    - 目标方法前的通知方法：数字小的先执行
    //    - 目标方法后的通知方法：数字小的后执行

}