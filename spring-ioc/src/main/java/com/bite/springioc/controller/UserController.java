package com.bite.springioc.controller;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {

    public void print() {
        System.out.println("do controller");
    }
}
