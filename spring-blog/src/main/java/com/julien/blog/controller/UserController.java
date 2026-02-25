package com.julien.blog.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.julien.blog.common.constants.Constants;
import com.julien.blog.entity.dataobject.UserInfo;
import com.julien.blog.entity.request.UserLoginRequest;
import com.julien.blog.entity.request.UserRegisterRequest;
import com.julien.blog.entity.response.UserInfoResponse;
import com.julien.blog.entity.response.UserLoginResponse;
import com.julien.blog.mapper.UserInfoMapper;
import com.julien.blog.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    private final UserInfoMapper userInfoMapper;

    public UserController(UserService userService, UserInfoMapper userInfoMapper) {
        this.userService = userService;
        this.userInfoMapper = userInfoMapper;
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

    @PostMapping("/register")
    public Boolean register(@RequestBody @Valid UserRegisterRequest registerRequest) {
        // 校验数据库中是否有该用户 有则直接跳转到登录页面，无则注册

        List<UserInfo> userInfos = userInfoMapper.selectList(new LambdaQueryWrapper<UserInfo>()
                .eq(UserInfo::getUserName, registerRequest.getUserName())
                .eq(UserInfo::getDeleteFlag, Constants.UN_DELETED));
        log.info("check user exist count:{}", userInfos.size());

        if (userInfos.isEmpty()) {
            return userService.register(registerRequest);
        }
        else {
            return false;
        }
    }
}
