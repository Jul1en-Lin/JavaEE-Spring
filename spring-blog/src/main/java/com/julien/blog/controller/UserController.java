package com.julien.blog.controller;

import com.julien.blog.entity.Request.UserLoginRequest;
import com.julien.blog.entity.response.UserInfoResponse;
import com.julien.blog.entity.response.UserLoginResponse;
import com.julien.blog.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("/login")
    public UserLoginResponse login(UserLoginRequest req) {
        log.info("用户登录，userName:{}",req.getUserName());
        return userService.login(req);
    }
}
