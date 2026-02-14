package com.julien.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.julien.blog.common.constants.Constants;
import com.julien.blog.common.exception.BlogException;
import com.julien.blog.common.utils.JwtUtil;
import com.julien.blog.entity.Request.UserLoginRequest;
import com.julien.blog.entity.dataobject.UserInfo;
import com.julien.blog.entity.response.UserInfoResponse;
import com.julien.blog.entity.response.UserLoginResponse;
import com.julien.blog.mapper.UserInfoMapper;
import com.julien.blog.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserInfoMapper userInfoMapper;
    @Override
    public UserLoginResponse login(@RequestBody @Valid UserLoginRequest req) {
        // 查询数据库信息
        UserInfo userInfo = userInfoMapper.selectOne(new QueryWrapper<UserInfo>().lambda()
                .eq(UserInfo::getUserName, req.getUserName())
                .eq(UserInfo::getDeleteFlag, Constants.UN_DELETED)
        );
        // 校验
        if (userInfo == null || userInfo.getId() < 0
                || !StringUtils.hasLength(userInfo.getPassword()))
            throw new BlogException("用户不存在或密码错误");

        // 校验成功，生成令牌
        Map<String, Object> claim = new HashMap<>();
        claim.put("id",userInfo.getId());
        claim.put("userName",userInfo.getUserName());
        String token = JwtUtil.generateToken(claim);

        return new UserLoginResponse(userInfo.getId(), token);
    }
}
