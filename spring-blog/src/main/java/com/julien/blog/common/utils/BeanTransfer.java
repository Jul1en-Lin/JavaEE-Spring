package com.julien.blog.common.utils;


import com.julien.blog.entity.dataobject.BlogInfo;
import com.julien.blog.entity.response.BlogInfoResponse;
import org.springframework.beans.BeanUtils;

/**
 * 将BlogInfo对象转成BlogInfoResponse
 */
public class BeanTransfer {

    public static BlogInfoResponse transfer(BlogInfo blogInfo) {
        BlogInfoResponse blogInfoResponse = new BlogInfoResponse();
        BeanUtils.copyProperties(blogInfo, blogInfoResponse);
        return blogInfoResponse;
    }
}
