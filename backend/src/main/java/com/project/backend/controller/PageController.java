package com.project.backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value = "/")
public class PageController {

    @GetMapping()
    public String getHomePage(Model model) {
        model.addAttribute("message", "This is home page");
        return "index";
    }
}
