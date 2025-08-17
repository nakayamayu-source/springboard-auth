package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "login";  // ここはテンプレート名（login.html）
    }

    @GetMapping("/login")
    public String login() {
        return "login";  // こちらもlogin.htmlを返すようにする例
    }
}
