package com.bite.spring.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @RequestMapping("/hello")
    public String sayHello(){
        System.out.println("hello String-boot-run!");// 控制台输出的
        return "hello String-boot-web!";// web 中看到的
    }
}
