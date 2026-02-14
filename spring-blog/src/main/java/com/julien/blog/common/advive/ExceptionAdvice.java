package com.julien.blog.common.advive;

import com.julien.blog.common.exception.BlogException;
import com.julien.blog.entity.response.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@ResponseBody
@ControllerAdvice
public class ExceptionAdvice {
    @ExceptionHandler
    public Object handler(Exception e) {
        log.error("发生异常, e:", e);
        //实际开发中, 不返回e.getMessage
        return Result.fail("发生异常");
    }

    @ExceptionHandler
    public Object handler(BlogException e) {
        log.error("发生异常, e:", e);
        return Result.fail("发生异常");
    }


}
