package com.example.restaurant.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    
    @GetMapping("/")
    public String index() {
        return "redirect:/menu";
    }
    
    @GetMapping("/menu")
    public String menu() {
        return "menu";
    }
    
    @GetMapping("/order")
    public String order() {
        return "order";
    }
}
