package com.bite.com.book.config;

import com.bite.com.book.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 注册拦截器
 * 将拦截器配置到项目中
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private LoginInterceptor loginInterceptor;

    /**
     * 除了excludePathPatterns之外，addPathPatterns内文件路径内的请求都会被拦截
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
//                        "/test/**",
                        "/user/login",
                        "/**/*.html",
                        "/css/**",
                        "/js/**",
                        "/**/**.ico",
                        "/pic/**");
    }
}
