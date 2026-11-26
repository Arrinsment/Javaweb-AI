package com.itheima;

import org.springframework.stereotype.Controller;
// ResponseEntity
import org.springframework.http.ResponseEntity;
// @RequestMapping
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


/**
 * 方式一：HttpServletResponse 设置响应数据
 */
@RestController
public class ResposeController {

    @RequestMapping("/Response")
        public void response(HttpServletResponse response) throws IOException {
        //1. 设置响应状态码
        response.setStatus(401);
        //2. 设置响应头
        response.setHeader("name", "itheima");
        //3. 设置响应体
        response.getWriter().write("<h1>hello response</h1>");
    }

    /**
     * 方式二：ResponseEntity Spring中去提供的方式
     */
    @RequestMapping("/response2")
    public ResponseEntity<String> response2(){
        return ResponseEntity
                .status(401) // 响应状态码
                .header("name", "javaweb-ai") // 响应头
                .body("<h1>hello response</h1>"); // 响应体
    }

}
