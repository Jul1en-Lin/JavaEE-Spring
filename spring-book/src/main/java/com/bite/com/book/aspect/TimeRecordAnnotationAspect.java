package com.bite.com.book.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

//@Order(2) // 数字越小，切面执行优先级越高 或者使用Ordered接口
@Slf4j
@Aspect
@Component
public class TimeRecordAnnotationAspect implements Ordered {
    @Around("@annotation(com.bite.com.book.aspect.TimeRecordAnnotation)")
    public Object timeRecordAnnotation(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("执行自定义注解TimeRecord");
        long start = System.currentTimeMillis();
        // 执行目标方法——连接点
        Object result = joinPoint.proceed();
        log.info("耗时：{} ms",System.currentTimeMillis() - start);
        return result;
    }

    @Override
    public int getOrder() {
        return 2;
    }
}
