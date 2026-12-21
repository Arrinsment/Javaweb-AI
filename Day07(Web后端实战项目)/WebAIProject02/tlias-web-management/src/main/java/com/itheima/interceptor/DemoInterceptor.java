package com.itheima.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

//这个类先去实现一个接口HandlerInterceptor
    //这个类就表示一个拦截器

@Slf4j
@Component //表示这个类是一个组件,可以被Spring容器管理(拦截器是Spring提供的)
public class DemoInterceptor implements HandlerInterceptor {


    //Ctrl+I去实现所有的方法

    //在目标资源(三层架构的方法比如Controller,service,mapper)方法执行之前执行,返回值表示是否继续执行目标资源方法,为true则继续执行,为false则不继续执行
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("preHandle.....");
        return true;
    }


    //在目标方法执行之后执行
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {

    }



    //在目标方法执行之后，视图渲染之后执行
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
       log.info("afterCompletion.....");
    }



}
