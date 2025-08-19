package com.sbs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";   // loads index.html
    }

    @GetMapping("/about")
    public String about() {
        return "about";   // loads about.html
    }

    @GetMapping("/profile")
    public String profile() {
        return "profile"; // loads profile.html
    }

    @GetMapping("/signin")
    public String login() {
        return "login";   // loads login.html
    }
}
