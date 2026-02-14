package com.julien.blog.common.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.Map;

@Slf4j
public class JwtUtil {
    // 生产环境中应从 application.yml 中读取，并保证密钥长度和复杂度
    private static final String SECRET_KEY = "YourSuperSecretKeyForBlogSystem";
    // Token 过期时间：24小时
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;

    private static final Algorithm ALGORITHM = Algorithm.HMAC256(SECRET_KEY);
    private static final JWTVerifier VERIFIER = JWT.require(ALGORITHM).build();

    /**
     * @return JWT Token 令牌
     */
    public static String generateToken(Map<String,Object> claim) {
        return JWT.create()
                .withClaim("userInfo", claim)// 载荷中存入非敏感基础信息
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .sign(ALGORITHM);
    }

    /**
     * 验证并解析 JWT Token
     *
     * @param token 前端传来的 Token
     * @return 解析后的 userId，若校验失败返回 null
     */
    public static String verifyAndGetUserId(String token) {
        try {
            // 如果 Token 篡改或过期，verify 方法会抛出异常
            DecodedJWT decodedJWT = VERIFIER.verify(token);
            Map<String, Object> map = decodedJWT.getClaim("userInfo").asMap();
            return map.get("id").toString();
        } catch (JWTVerificationException e) {
            // 记录日志：校验失败 (过期或签名错误)
            log.warn("JWT验证失败: {}", e.getMessage());
            return null;
        }
    }
}
