package com.smartai.smart_ai_da.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "index.html";
    }
    
    @GetMapping("/login")
    public String login() {
        return "index.html";
    }
    
    @GetMapping("/register")
    public String register() {
        return "index.html";
    }
    
    @GetMapping("/agents")
    public String agents() {
        return "index.html";
    }
}