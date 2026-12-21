package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class MyAspect6 {

    @Before("execution(* com.itheima.service.*.*(..))")

    //连接点
    //
    //- 在 Spring 中用JoinPoint抽象了连接点，用它可以获得方法执行时的相关信息，如目标类名、方法名、方法参数等。
    //- 对于 @Around 通知，获取连接点信息只能使用 ProceedingJoinPoint
    //- 对于其它四种通知，获取连接点信息只能使用JoinPoint，它是 ProceedingJoinPoint 的父类型
    //
    //对应你前面那四个 “获取目标对象 / 类 / 方法 / 参数” 的注释：@Around(环绕类) 里拿 `ProceedingJoinPoint pjp`，
    // 其他四个通知（@Before/@After/@AfterReturning/@AfterThrowing）(非环绕类)方法参数里写 `JoinPoint joinPoint`。


    public void before(JoinPoint joinPoint){
        log.info("before ....");
        //1. 获取目标对象
        Object target = joinPoint.getTarget();
        log.info("获取目标对象: {}", target);

        //2. 获取目标类
        String  className = joinPoint.getTarget().getClass().getName();
        log.info("获取目标类: {}", className);

        //3. 获取目标方法
        String methodName = joinPoint.getSignature().getName();
        log.info("获取目标方法: {}", methodName);

        //4. 获取目标方法参数
        Object[] args = joinPoint.getArgs();
        log.info("获取目标方法参数: {}", Arrays.toString(args));
    }


    @Around("execution(* com.itheima.service.*.*(..))")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        log.info("around ... before ....");

        Object result = pjp.proceed();

        log.info("around ... after ....");
        return result;


    }
}