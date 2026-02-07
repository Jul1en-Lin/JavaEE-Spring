package com.bite.com.book.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Component // 不可漏
@Slf4j
@Aspect
public class TimeRecordAspect {
    @Around("execution(* com.bite.com.book.controller.*.*(..))")
    public Object recordTime(ProceedingJoinPoint joinpoint) throws Throwable {
        log.info("执行切面");
        long start = System.currentTimeMillis();
        // 执行目标方法——连接点
        Object result = joinpoint.proceed();
        log.info("耗时：{} ms",System.currentTimeMillis() - start);
        return result;
    }
}
