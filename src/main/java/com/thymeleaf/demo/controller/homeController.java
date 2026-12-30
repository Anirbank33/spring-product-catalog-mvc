package com.thymeleaf.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/")
public class homeController {

    @GetMapping
    public String homePage(Model model) {
        List<String> names = List.of("Anirban kar", "Solanki paul");
        model.addAttribute("names", names);
        model.addAttribute("num", 7);
        return "home";
    }

    @PostMapping
    public String homePage(
            Model model,
            @RequestParam(defaultValue = "0") Integer num1,
            @RequestParam(defaultValue = "0") Integer num2) {
        Integer result = num1 + num2;
        model.addAttribute("names", List.of("abc", "xyz"));
        model.addAttribute("result", result);
        return "home";
    }
}
