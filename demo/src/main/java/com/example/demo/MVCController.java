package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MVCController {
    @GetMapping("/")
    public String getHome(){
        return "homePage";
    }
    @GetMapping("/login")
    public String showLoginPage(){
        return "loginPage";
    }
    @GetMapping("/showManagers")
    public String showManagers(){
        return "managersPage";
    }
    @GetMapping("/showAdmins")
    public String showAdmins(){
        return "adminsPage";
    }
    @GetMapping("/accessDenied")
    public String accessDenied(){
        return "accessDeniedPage";
    }
}
