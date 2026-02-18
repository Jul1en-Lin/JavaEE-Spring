package com.julien.blog.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
@Slf4j
public class Md5Util {
    /**
     * 加密密码 md5(盐值+明文)
     * @return salt+Md5(盐值+明文)
     */
    public static String encrypt(String password) {
        String salt = UUID.randomUUID().toString().replace("-","");
        String finalPassword = salt + password;
        // 加密
        String encryptPassword = DigestUtils.md5DigestAsHex(finalPassword.getBytes(StandardCharsets.UTF_8));
        return  salt + encryptPassword;
    }

    /**
     * 校验密码
     */
    public static Boolean verify(String inputPassword, String encryptPassword) {
        if (!StringUtils.hasLength(inputPassword)
            || !StringUtils.hasLength(encryptPassword)) return false;
        if (encryptPassword.length() != 64) {
            log.error("密文错误，encryptPassword:{}", encryptPassword);
            return false;
        }
        String salt = encryptPassword.substring(0,32);
        String verifyPassword = DigestUtils.md5DigestAsHex((salt + inputPassword).getBytes(StandardCharsets.UTF_8));
        return ((salt + verifyPassword).equals(encryptPassword));

    }
}
