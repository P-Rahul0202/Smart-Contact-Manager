package com.scm.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;


import com.scm.services.Userservice;



@Controller
@RequestMapping("/user")
public class UserController {

    private Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private Userservice userservice;


    //user dashboard page

    @RequestMapping(value = "/dashboard")
    public String requestMethodName() {
        return "user/dashboard";
    }
    
    //user profile page

    @RequestMapping(value = "/profile")
    // we are passing authentication bcz we can get the who is logged in
    public String userProfile(Model model,Authentication authentication) {
       
        return "user/profile";
    }
}
