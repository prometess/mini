package com.human.mini.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class LoginController {
    @PostMapping("/login")
    public String postMethodName(@RequestParam("loginId") String loginId,
            @RequestParam("password") String password) {
        System.out.println(loginId + password);
        return "main/index";
    }

    @GetMapping("/login")
    public String getMethodName() {
        return "login/login";
    }
    
    
}
