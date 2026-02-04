package com.bite.com.book.controller;

import com.bite.com.book.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping(value = "/login")
    public boolean login(String name, String password, HttpSession session) {
        // 判断是否为空
        if (!StringUtils.hasLength(name)
            || !StringUtils.hasLength(password)) return false;

        // 登录成功后设置session,service层实现
//        if (result) {
//            session.setAttribute("USER_SESSION",name);
//        }
        return userService.checkPassword(name,password,session);
    }
}
