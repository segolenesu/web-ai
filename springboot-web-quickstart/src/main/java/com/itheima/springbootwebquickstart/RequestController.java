package com.itheima.springbootwebquickstart;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RequestController {
    @RequestMapping("/request")
    public String request(HttpServletRequest request) {
        //1. 获取请求的方式
        String requestMethod = request.getMethod();
        System.out.println(requestMethod);
        //2. 获取请求地址
        String requestURL = request.getRequestURL().toString();
        //3. 获取请求的URI(不包含域名和端口号)
        String uri = request.getRequestURI();
        //4. 获取请求的参数
        String name = request.getParameter("name");
        //5. 获取请求头
        String accept = request.getHeader("Accept");

        return "ok";
    }
}
