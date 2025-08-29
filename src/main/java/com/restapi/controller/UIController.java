package com.restapi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UIController {

    @GetMapping("/")
    public String homePage(@RequestParam(required = false) String name, Model model) {
        if (name != null) {
            model.addAttribute("message", "Hello, " + name + "!");
        } else {
            model.addAttribute("message", "Enter your name below:");
        }
        return "index";
    }
}
