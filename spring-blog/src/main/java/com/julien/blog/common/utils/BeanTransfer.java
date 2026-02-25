package com.julien.blog.common.utils;


import com.julien.blog.entity.dataobject.BlogInfo;
import com.julien.blog.entity.dataobject.UserInfo;
import com.julien.blog.entity.request.BlogInfoRequest;
import com.julien.blog.entity.request.UserRegisterRequest;
import com.julien.blog.entity.response.BlogInfoResponse;
import com.julien.blog.entity.response.UserInfoResponse;
import org.springframework.beans.BeanUtils;

/**
 * 将BlogInfo对象转成BlogInfoResponse
 * 转换对象
 */
public class BeanTransfer {

    public static BlogInfoResponse transfer(BlogInfo blogInfo) {
        BlogInfoResponse blogInfoResponse = new BlogInfoResponse();
        BeanUtils.copyProperties(blogInfo, blogInfoResponse);
        return blogInfoResponse;
    }

    public static UserInfoResponse transfer(UserInfo userInfo) {
        UserInfoResponse userInfoResponse = new UserInfoResponse();
        BeanUtils.copyProperties(userInfo, userInfoResponse);
        return userInfoResponse;
    }

    public static BlogInfo transfer(BlogInfoRequest blogInfoRequest) {
        BlogInfo blogInfo = new BlogInfo();
        BeanUtils.copyProperties(blogInfoRequest, blogInfo);
        return blogInfo;
    }

    public static UserInfo transfer(UserRegisterRequest registerRequest) {
        UserInfo userInfo = new UserInfo();
        BeanUtils.copyProperties(registerRequest, userInfo);
        return userInfo;
    }
}
