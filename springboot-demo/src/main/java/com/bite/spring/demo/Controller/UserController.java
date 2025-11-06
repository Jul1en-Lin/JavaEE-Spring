package com.bite.spring.demo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/user")
@RestController
public class UserController {
    @RequestMapping("/fun1")
    public int fun1(int a,int b){
        return a+b;
    }
}
