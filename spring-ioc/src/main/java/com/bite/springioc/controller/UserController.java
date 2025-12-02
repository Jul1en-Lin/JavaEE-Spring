package com.bite.springioc.controller;

import com.bite.springioc.rep.UserRepository;
import com.bite.springioc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {

    // 属性注入
//    @Autowired
//    private UserService service;
//    @Autowired
//    private UserRepository repository;

    /**********************************/
    // 构造方法注入
//    private UserService service;
//    private UserRepository repository;
//
//    @Autowired
//    public UserController(UserService userService,UserRepository userRepository) {
//        System.out.println("执行有参构造方法1");
//        this.service = userService;
//        this.repository = userRepository;
//    }
//
//
//    public UserController(UserService userService) {
//        System.out.println("执行有参构造方法2");
//        this.service = userService;
//    }
//
//    public UserController() {
//        System.out.println("执行无参构造方法");
//    }

    /**********************************/
    // Setter 方法注入
//    private UserService service;
//    private UserRepository repository;
//
//    @Autowired
//    public void setUserService(UserService service) {
//        this.service = service;
//    }
//
//    @Autowired
//    public void setUserService(UserRepository repository) {
//        this.repository = repository;
//    }

//    public void print() {
//        service.print();
//        repository.print();
//        System.out.println("do controller");
//    }
}
