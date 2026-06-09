package com.human.mini.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class MainController {
    @GetMapping("/")
    public String getMethodName(Model model) {
        model.addAttribute("message", "환영");
        String[] fruits = {"바나나", "사과", "포도", "딸기"};
        model.addAttribute("fruits", fruits);

        return "main/index";
    }

}
