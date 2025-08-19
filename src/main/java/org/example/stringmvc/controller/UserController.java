package org.example.stringmvc.controller;

import org.example.stringmvc.entities.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/user")
public class UserController {
    private final 


    @RequestMapping("/register")
    public ModelAndView register() {
        ModelAndView mv = new ModelAndView("register");
        mv.addObject("user", new User());
        return mv;
    }
    @PostMapping("/register")
    public ModelAndView register(@ModelAttribute User user) {
        System.out.println("Đăng ký " + user.getUsername() + ' ' + user.getEmail());
        ModelAndView mv = new ModelAndView("register");
        mv.addObject("user", new User());
        return mv;
    }
}
