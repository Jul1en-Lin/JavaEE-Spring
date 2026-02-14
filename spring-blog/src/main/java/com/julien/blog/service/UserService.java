package com.julien.blog.service;

import com.julien.blog.entity.Request.UserLoginRequest;
import com.julien.blog.entity.response.UserInfoResponse;
import com.julien.blog.entity.response.UserLoginResponse;

public interface UserService {
    UserLoginResponse login(UserLoginRequest req);
}
