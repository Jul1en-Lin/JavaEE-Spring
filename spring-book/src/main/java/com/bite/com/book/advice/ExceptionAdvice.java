package com.bite.com.book.advice;

import com.bite.com.book.entity.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * ResponseBody: 确保异常处理后的结果直接以 JSON 形式返回给前端，而不是去寻找 HTML 页面。
 */
@Slf4j
@ResponseBody
@ControllerAdvice
public class ExceptionAdvice {
    @ExceptionHandler
    public Object handler(Exception e) {
        log.error("发生内部错误, e:{}", e.getMessage());
        return Result.fail("内部错误");
    }

    @ExceptionHandler
    public Object handler(ArithmeticException e){
        log.error("发生算术错误, e:{}", e.getMessage());
        return Result.fail("发生算术异常");
    }

    @ExceptionHandler
    public Object handler(NullPointerException e){
        log.error("发生空指针, e:{}", e.getMessage());
        return Result.fail("发生空指针异常");
    }


}
