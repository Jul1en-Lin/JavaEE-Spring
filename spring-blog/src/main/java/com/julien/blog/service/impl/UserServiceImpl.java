package com.julien.blog.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.julien.blog.common.constants.Constants;
import com.julien.blog.common.exception.BlogException;
import com.julien.blog.common.utils.BeanTransfer;
import com.julien.blog.common.utils.JwtUtil;
import com.julien.blog.common.utils.Md5Util;
import com.julien.blog.entity.request.UserLoginRequest;
import com.julien.blog.entity.dataobject.BlogInfo;
import com.julien.blog.entity.dataobject.UserInfo;
import com.julien.blog.entity.request.UserRegisterRequest;
import com.julien.blog.entity.response.UserInfoResponse;
import com.julien.blog.entity.response.UserLoginResponse;
import com.julien.blog.mapper.BlogInfoMapper;
import com.julien.blog.mapper.UserInfoMapper;
import com.julien.blog.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private BlogInfoMapper blogInfoMapper;
    @Autowired
    private UserInfoMapper userInfoMapper;

    @Override
    public UserLoginResponse login(UserLoginRequest req) {
        // 查询数据库信息
        UserInfo userInfo = userInfoMapper.selectOne(new QueryWrapper<UserInfo>().lambda()
                .eq(UserInfo::getUserName, req.getUserName())
                .eq(UserInfo::getDeleteFlag, Constants.UN_DELETED)
        );
        // 校验用户是否存在
        if (userInfo == null) {
            throw new BlogException("用户不存在");
        }
        // 校验密码(md5)
        if (!Md5Util.verify(req.getPassword(), userInfo.getPassword())) {
            throw new BlogException("密码错误");
        }

        // 校验成功，生成token令牌
        Map<String, Object> claim = new HashMap<>();
        claim.put("id",userInfo.getId());
        claim.put("userName",userInfo.getUserName());
        String token = JwtUtil.generateToken(claim);

        return new UserLoginResponse(userInfo.getId(), token);
    }

    @Override
    public UserInfoResponse getUserInfo(Integer userId) {
        UserInfo userInfo = getUserInfoById(userId);
        return BeanTransfer.transfer(userInfo);
    }

    @Override
    public UserInfoResponse getAuthorInfo(Integer blogId) {
        BlogInfo blogInfo = getBlogInfo(blogId);
        UserInfo userInfo = getUserInfoById(blogInfo.getUserId());
        return BeanTransfer.transfer(userInfo);
    }

    @Override
    public Boolean register(UserRegisterRequest registerRequest) {
        log.info("用户注册名:{}",registerRequest.getUserName());
        registerRequest.setPassword(Md5Util.encrypt(registerRequest.getPassword()));
        UserInfo userInfo = BeanTransfer.transfer(registerRequest);
        userInfo.setDeleteFlag(Constants.UN_DELETED);
        int result = userInfoMapper.insert(userInfo);
        return result != 0;
    }

    // 提取公共功能

    /**
     * 根据用户id获取用户消息
     */
    public UserInfo getUserInfoById(Integer userId) {
        log.info("查看用户详情，id：{}",userId);
        UserInfo userInfo = userInfoMapper.selectOne(new LambdaQueryWrapper<UserInfo>()
                .eq(UserInfo::getId,userId)
                .eq(UserInfo::getDeleteFlag,Constants.UN_DELETED));
        if (userInfo == null || userInfo.getId() < 0) throw new BlogException("用户id不存在");
        return userInfo;
    }

    /**
     * 根据博客id获取博客信息
     */
    public BlogInfo getBlogInfo(Integer blogId) {
        log.info("获取博客信息，blogId：{}",blogId);
        BlogInfo blogInfo = blogInfoMapper.selectOne(new QueryWrapper<BlogInfo>().lambda()
                .eq(BlogInfo::getId,blogId)
                .eq(BlogInfo::getDeleteFlag, Constants.UN_DELETED));
        if (blogInfo == null || blogInfo.getId() < 0)
            throw new BlogException("博客不存在");
        return blogInfo;
    }
}
