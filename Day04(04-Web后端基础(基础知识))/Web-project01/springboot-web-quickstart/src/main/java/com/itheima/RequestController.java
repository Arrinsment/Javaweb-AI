package com.itheima;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController //请求处理类
public class RequestController {

    @RequestMapping("/request")
    public String request(HttpServletRequest request){

        //1.获取请求参数 name, age
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        System.out.println("name = " + name + ", age = " + age);

        //2.获取请求url地址
        String uri = request.getRequestURI();//request
        String url = request.getRequestURL().toString();//http://localhost:8080/request

        System.out.println("uri = " + uri);//request
        System.out.println("url = " + url);////http://localhost:8080/request

        //3.获取请求方式  Get or POST
        String method = request.getMethod();
        System.out.println("method = " + method);

        //4.获取请求头
        String header = request.getHeader("User-Agent");
        System.out.println("header = " + header);

        //5.获取请求协议
        //protocol n.协议
        String  protocol = request.getProtocol();//HTTP/1.1
        System.out.println("请求协议: "+ protocol);

        return "request success";

    }
}
