package com.julien.blog.controller;

import com.julien.blog.entity.request.UserLoginRequest;
import com.julien.blog.entity.response.UserInfoResponse;
import com.julien.blog.entity.response.UserLoginResponse;
import com.julien.blog.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public UserLoginResponse login(@RequestBody @Valid UserLoginRequest req) {
        log.info("用户登录，userName:{}",req.getUserName());
        return userService.login(req);
    }

    @GetMapping("/getUserInfo")
    public UserInfoResponse getUserInfo(@NotNull(message = "作者id不能为空") Integer userId) {
        log.info("获取用户信息，userId：{}",userId);
        return userService.getUserInfo(userId);
    }

    @GetMapping("/getAuthorInfo")
    public UserInfoResponse getAuthorInfo(@NotNull(message = "博客id不能为空") Integer blogId) {
        log.info("根据博客id获取作者id，blogId：{}",blogId);
        return userService.getAuthorInfo(blogId);
    }


}
