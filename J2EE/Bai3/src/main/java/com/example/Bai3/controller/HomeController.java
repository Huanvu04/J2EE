package com.example.Bai3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // Lưu ý: Dùng @Controller, KHÔNG dùng @RestController
public class HomeController {

    @GetMapping("/home")
    public String index() {
        // Trả về chuỗi "index".
        // Spring Boot sẽ tìm file tên là "index.html" trong thư mục templates
        return "index";
    }
}