package com.julien.blog.common.advive;

import com.julien.blog.common.exception.BlogException;
import com.julien.blog.entity.response.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@Slf4j
@ResponseBody
@ControllerAdvice
public class ExceptionAdvice {

    @ExceptionHandler
    public Object handler(Exception e) {
        log.error("发生异常, e:", e);
        // 实际开发中, 不返回e.getMessage
        return Result.fail("发生异常");
    }


    @ExceptionHandler
    public Object handler(BlogException e) {
        log.error("发生异常, e:", e);
        return Result.fail(e.getMessage());
    }

    /**
     * 处理 @Valid 参数校验失败异常
     * 提取 @NotBlank / @Size 等注解中定义的 message 返回给前端
     */
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ExceptionHandler
    public Object handler(MethodArgumentNotValidException e) {
        BindingResult bindingResult = e.getBindingResult();
        // 取第一个校验失败的字段错误信息
        FieldError fieldError = bindingResult.getFieldError();
        String message = fieldError != null ? fieldError.getDefaultMessage() : "参数校验失败";
        log.warn("参数校验失败: {}", message);
        return Result.fail(message);
    }
}

