package com.bite.spring.demo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HiController {
    @RequestMapping("sayHi")
    public String sayhi() {
        return "hey bitch!";
    }
}
