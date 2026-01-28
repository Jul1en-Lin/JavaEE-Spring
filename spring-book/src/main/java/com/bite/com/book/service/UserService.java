package com.bite.com.book.service;

import com.bite.com.book.entity.UserInfo;
import com.bite.com.book.mapper.UserInfoMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Slf4j
@Service
public class UserService {
    @Autowired
    private UserInfoMapper userInfoMapper;

    public Boolean checkPassword(String name,String password) {
        UserInfo info = userInfoMapper.queryUserById(name);
        if (!StringUtils.hasLength(password)
            || !password.equals(info.getPassword())) {
            log.error("用户name:{name},请重新输入密码");
            return false;
        }
        return true;
    }
}
