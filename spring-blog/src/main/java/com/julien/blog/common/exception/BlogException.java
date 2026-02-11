package com.julien.blog.common.exception;

import com.julien.blog.entity.response.Result;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * 自定义异常，便于捕获
 */
public class BlogException extends RuntimeException{


    private Result result;

    public BlogException(String message) {
        result.setErrMsg(message);
    }

    public BlogException(Integer code, String message) {
        result.setCode(code);
        result.setErrMsg(message);
    }
}
