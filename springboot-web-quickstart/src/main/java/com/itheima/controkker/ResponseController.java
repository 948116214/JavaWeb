package com.itheima.controkker;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResponseController {

    @RequestMapping("/response1")
    public void response1(HttpServletResponse response) throws  Exception{
        //1.设置响应状态码
        response.setStatus(401);

        //2.设置响应头
        response.setHeader("name", "itheima");

        //3.设置响应体
        response.getWriter().write("<h1>hello response1</h1>");

    }
    @RequestMapping("/response2")
    public ResponseEntity<String> response2() {
        return ResponseEntity
                .status(200)
                .header("name", "heima")
                .body("<h1>hello response2</h1>");
    }

}
