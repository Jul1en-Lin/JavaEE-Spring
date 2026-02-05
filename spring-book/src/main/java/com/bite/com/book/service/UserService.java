package com.bite.com.book.service;

import com.bite.com.book.entity.UserInfo;
import com.bite.com.book.mapper.UserInfoMapper;
import com.bite.com.book.constants.Constant;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Slf4j
@Service
public class UserService {
    @Autowired
    private UserInfoMapper userInfoMapper;

    public Boolean checkPassword(String name, String password, HttpSession session) {
        UserInfo userInfo = userInfoMapper.queryUserById(name);
        if (userInfo == null) {
            log.error("用户name:{name},不存在");
            return false;
        }
        if (!StringUtils.hasLength(password)
                || !password.equals(userInfo.getPassword())) {
            log.error("用户name:{name},请重新输入密码");
            return false;
        }
        // 密码正确后存入session中,由于将密码直接存储到session不安全
        // 故存储到对象中，再将对象存储到session,需要再从对象中取
        // 固定的字符串一般放入Constant中
        userInfo.setPassword("xxx");
        session.setAttribute(Constant.SESSION_USER_KEY, userInfo);
        return true;
    }
}
