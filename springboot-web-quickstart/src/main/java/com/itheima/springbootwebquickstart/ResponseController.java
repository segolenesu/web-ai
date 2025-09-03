package com.itheima.springbootwebquickstart;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

import static jakarta.servlet.http.HttpServletResponse.SC_OK;

@RestController
public class ResponseController {
    @RequestMapping("/response")
    public void response(HttpServletResponse response) throws IOException {
        //1. 设置响应状态码
        response.setStatus(SC_OK); // 200 OK
        //2. 设置响应头
        response.setHeader("name", "mike");
        //3. 设置响应体
        response.getWriter().write("<h1>hello mike gor</h1>");
    }

    @RequestMapping("/response2")
    public ResponseEntity<String> response2() {
        // 使用ResponseEntity构建响应
        return ResponseEntity.ok()
                .header("name", "mike")
                .body("<h1>hello mike gor</h1>");
    }
}
