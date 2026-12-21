package com.itheima.filter;

import com.itheima.utils.CurrentHolder;
import com.itheima.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
//@WebFilter("/*")//拦截所有请求
public class TokenFilter implements Filter {


    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        //1.请求
        //`HttpServerRequest` 就是把这一次 HTTP 请求里所有东西打包在一起的一个对象，请求参数只是它里面其中一部分。
        //拆开理解（对应你学的 SpringBoot / Web 拦截）：
        //浏览器发一条 HTTP 请求过来，里面包含一大堆内容：
        //- 请求地址（url、请求路径）
        //- 请求方式 GET / POST
        //- 请求头（Header：token、Content-Type、User-Agent）
        //- 请求参数：
        //  - GET：url 后面 `?id=1` 这种参数
        //  - POST：表单、json 里提交的数据
        //- 请求体 body
        //框架收到这条请求之后，统一把全部信息封装进一个对象，在 Servlet 里是`HttpServletRequest`，

        //2.响应
        //- 响应：HttpServletResponse（Servlet） 装服务器要发给浏览器的全部内容
        //里面放这些东西：
        //1. **响应状态码**：200 成功、401 未登录、404 找不到、500 异常
        //2. **响应头**：`Content-Type`、`token`、`Cache-Control` 等
        //3. **响应体（就是返回的数据）**：JSON、字符串、页面、文件


        //所以我们要先去把ServletRequest` 强制转换成`HttpServerletRequest`
        //所以我们要先去把ServletRespose` 强制转换成`HttpServerletRespose`

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;


        //1. 获取到请求路径
        String requestURI = httpRequest.getRequestURI();//URI不包括ip和端口号比如 emps/login

        //2. 判断是否是登录请求，如果路径中包含 /login，说明是登录操作，放行
        if (requestURI.contains("login")) {
            log.info("登录请求，放行{}", requestURI);
            chain.doFilter(request, response);
            return;
        }

        //3. 获取请求头中的token
        String token = httpRequest.getHeader("token");

        //4. 判断token是否存在，如果不存在，说明用户没有登录，返回错误信息(响应401状态码)
        if (token == null || token.isEmpty()) {
            log.info("token不存在，返回错误信息(响应401状态码)");
            httpResponse.setStatus(401);
            return;
        }

        //5. 如果token存在，校验令牌，如果校验失败 -> 返回错误信息(响应401状态码)
        try {
            Claims claims = JwtUtils.parseJwt(token);
            Integer empId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId); //存入
            log.info("当前登录员工工ID: {}, 将其存入ThreadLocal", empId);

        } catch (Exception e) {
            log.info("令牌非法，响应401");
            httpResponse.setStatus(401);
            return;
        }

        //6. 校验通过，放行
        log.info("令牌校验通过，放行");
        chain.doFilter(request, response);


        //7. 删除 ThreadLocal 中的数据
        CurrentHolder.remove();

    }
}
