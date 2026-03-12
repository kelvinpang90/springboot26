package com.pwk.springboot26.controller;

import com.pwk.springboot26.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    private UserService userService;

    @RequestMapping("/hello")
    public String hello(String name){
        userService.findAll();
        System.out.println(name);
        return name;
    }
}
