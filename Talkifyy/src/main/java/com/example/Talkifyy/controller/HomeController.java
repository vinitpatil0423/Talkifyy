package com.example.Talkifyy.controller;

import com.example.Talkifyy.Model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("user", new User()); // 🔥 VERY IMPORTANT
        return "index";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }
}
