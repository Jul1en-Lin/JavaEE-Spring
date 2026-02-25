package com.julien.blog.service;

import com.julien.blog.entity.request.UserLoginRequest;
import com.julien.blog.entity.request.UserRegisterRequest;
import com.julien.blog.entity.response.UserInfoResponse;
import com.julien.blog.entity.response.UserLoginResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface UserService {
    UserLoginResponse login(UserLoginRequest req);

    // 获取用户信息
    UserInfoResponse getUserInfo(@NotNull Integer userId);

    // 根据博客id获取作者信息，调用getUserInfo接口
    UserInfoResponse getAuthorInfo(@NotNull Integer blogId);

    Boolean register(@Valid UserRegisterRequest registerRequest);
}
