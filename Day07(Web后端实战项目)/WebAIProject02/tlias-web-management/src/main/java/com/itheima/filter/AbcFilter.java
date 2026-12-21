package com.itheima.filter;

import jakarta.servlet.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

//如果有多个过滤器，过滤器的执行顺序，取决于过滤器的名字 按照字符串顺序比如abc 比如 AbcFilter先于DemoFilter执行


//拦截路径	urlPatterns 值	 含义
//拦截具体路径	/login	     只有访问 /login 路径时，才会被拦截
//目录拦截	    /emps/*	     访问/emps 下的所有资源，都会被拦截
//拦截所有	    /*	         访问所有资源，都会被拦截


//拦截所有请求(/*代表所有请求)
//@WebFilter(urlPatterns = "/*")
@Slf4j
public class AbcFilter implements Filter {

    //初始化方法,web服务器启动的时候执行,只执行一次
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("init 初始化方法 .........");
        Filter.super.init(filterConfig);
    }

    //拦截到请求之后去执行,会执行多次
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) throws IOException, ServletException {
         log.info("拦截到了请求........");

         //放行
         filterChain.doFilter(request,response);

    }

    //销毁方法,web服务器关闭的时候去执行,只执行一次
    @Override
    public void destroy() {
        log.info("destory 销毁方法 .........");
        Filter.super.destroy();
    }
}
