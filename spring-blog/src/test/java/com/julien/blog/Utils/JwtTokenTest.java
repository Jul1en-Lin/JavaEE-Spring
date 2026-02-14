package com.julien.blog.Utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@SpringBootTest
public class JwtTokenTest {
    // 生产环境中应从 application.yml 中读取，并保证密钥长度和复杂度
    private static final String SECRET_KEY = "YourSuperSecretKeyForBlogSystem";
    // Token 过期时间：24小时
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;

    private static final Algorithm ALGORITHM = Algorithm.HMAC256(SECRET_KEY);
    private static final JWTVerifier VERIFIER = JWT.require(ALGORITHM).build();

    /**
     * @return JWT Token 令牌
     */
    @Test
    public void generateToken() {
        Map<String , Object> claim = new HashMap<>();
        claim.put("id", 1);
        claim.put("name", "zhangsan");

        System.out.println(JWT.create()
                .withClaim("userInfo", claim)// 载荷中存入非敏感基础信息
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .sign(ALGORITHM));
    }

    /**
     * 验证并解析 JWT Token
     * @return 解析后的 userId，若校验失败返回 null
     */
    @Test
    public void verifyAndGetUserId() {
        String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VySW5mbyI6eyJuYW1lIjoiemhhbmdzYW4iLCJpZCI6MX0sImlhdCI6MTc3MTA4MTYxMywiZXhwIjoxNzcxMTY4MDEzfQ.uA24raWUiid3FWtUSo8ZjXwnyVIMgvlhQU0pP1QBPlk";
        try {
            // 如果 Token 篡改或过期，verify 方法会抛出异常
            DecodedJWT decodedJWT = VERIFIER.verify(token);
            Map<String, Object> userInfo = decodedJWT.getClaim("userInfo").asMap();
            System.out.println("id: " + userInfo.get("id"));
            System.out.println("name: " + userInfo.get("name"));
        } catch (JWTVerificationException e) {
            // 记录日志：校验失败 (过期或签名错误)
            log.warn("JWT验证失败: {}", e.getMessage());
        }
    }
}
