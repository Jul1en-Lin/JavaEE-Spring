package com.bite.com.book.interceptor;

import com.bite.com.book.constants.Constant;
import com.bite.com.book.entity.Result;
import com.bite.com.book.entity.UserInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.io.OutputStream;

/**
 * 定义拦截器
 * 具体内容
 */
@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {

    private final ObjectMapper objectMapper;

    public LoginInterceptor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("目标方法执行前执行");
        HttpSession session = request.getSession();
        // 判断用户是否登录
        UserInfo attribute = (UserInfo)session.getAttribute(Constant.SESSION_USER_KEY);
        if (attribute == null || attribute.getId() <= 0) {
            // 给前端返回信息 便于判断
            response.setStatus(401); // 401 用户未登录
            response.setContentType("application/json;charset=UTF-8"); // 设置响应类型为JSON
            ServletOutputStream outputStream = response.getOutputStream();
            Result<Object> objectResult = Result.unLogin();// 设置返回信息
            byte[] bytes = objectMapper.writeValueAsBytes(objectResult);
            outputStream.write(bytes);
            // 记得清缓存并关闭
            outputStream.flush();
            outputStream.close();
            return false; // false：拦截
        }
        return true; // true: 放行
    }
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        log.info("目标方法执行后执行");
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        log.info("视图渲染后执行");
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }

}
