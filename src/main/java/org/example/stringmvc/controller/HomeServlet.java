package org.example.stringmvc.controller;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/home")
public class HomeServlet {
    @RequestMapping("/homepage")
    public String homePage() {
        return "home/homepage";
    }
}
