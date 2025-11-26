package com.bite.springioc.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    public void print() {
        System.out.println("do service");
    }
}
