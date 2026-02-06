package com.bite.com.book.advice;

import com.bite.com.book.entity.Result;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@ControllerAdvice
public class ResponseAdvice implements ResponseBodyAdvice {

    @Autowired
    private ObjectMapper objectMapper;


    // 1. 判断哪些接口需要包装
    // true: 需要处理，交给beforeBodyWrite
    // false: 我鸟都不鸟你
    @Override
    public boolean supports(MethodParameter returnType, Class converterType) {
        return true;
    }

    // 2. 在这里对返回的对象进行处理
    // body 为目标方法返回的结果
    @SneakyThrows
    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        // String 类型的特殊性
        if (body instanceof String) {
            return objectMapper.writeValueAsString(Result.success(body));
        }
        // 如果body已经是Result对象，则直接返回
        if (body instanceof Result<?>) return body;
        return Result.success(body);
    }
}
