package com.bite.springioc.service;

import com.bite.springioc.entity.Student;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    @Qualifier("544")
    @Resource(name = "bbb")
    private Student ss;

    public void print() {
        System.out.println(ss);
        System.out.println("do service");
    }
}
