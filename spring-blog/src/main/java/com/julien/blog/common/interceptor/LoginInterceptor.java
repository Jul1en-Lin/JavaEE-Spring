package com.julien.blog.common.interceptor;

import com.julien.blog.common.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    /**
     * 从请求头中拿到token 校验
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("User-Token");
        if (!StringUtils.hasLength(token)) {
            response.setStatus(401);
            return false;
        }
        Map<String, Object> map = JwtUtil.verifyAndGetUserId(token);
        if (map == null || map.isEmpty()) {
            response.setStatus(401);
            return false;
        }
        return true;
    }
}
