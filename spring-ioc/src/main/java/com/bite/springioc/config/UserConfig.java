package com.bite.springioc.config;


import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {
    public void print() {
        System.out.println("do config");
    }
}
