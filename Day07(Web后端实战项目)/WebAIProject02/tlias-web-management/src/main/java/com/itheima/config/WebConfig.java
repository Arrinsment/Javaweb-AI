package com.itheima.config;

import com.itheima.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//Interceptor
//拦截范围一般不在拦截器 `TokenInterceptor` 本身写，而是单独在 `WebConfig` 配置类里，通过addPathPatterns声明。
//然后过滤器是写在`@WebFilter("/*")`，直接打在 Filter 类上，简单；

//拦截路径	含义	举例
//  *	        一级路径	            能匹配 /depts、/emps、/login，       不能匹配 /depts/1
//  **	        任意级路径	        能匹配 /depts、/depts/1、/depts/1/2
//  depts/*	    /depts 下的一级路径	能匹配 /depts/1，                    不能匹配 /depts/1/2、/depts
//  depts/**	/depts 下的任意级路径	能匹配 /depts、/depts/1、/depts/1/2， 不能匹配 /emps/1
@Configuration
public class WebConfig implements WebMvcConfigurer {

    //注入我们自己写的登录校验拦截器
    @Autowired
    private TokenInterceptor tokenInterceptor;

    /**
     * 注册拦截器，并声明拦截哪些路径、放行哪些路径
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenInterceptor)
                //拦截所有路径：登录之后访问任何业务接口都要先校验令牌
                .addPathPatterns("/**")
                //放行登录接口：登录时还没有令牌，必须直接放行，否则死循环进不去系统
                .excludePathPatterns("/login");
    }
}
