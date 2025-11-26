package com.bite.springioc.component;

import org.springframework.stereotype.Component;

@Component
public class UserComponent {
    public void print() {
        System.out.println("do component");
    }
}
