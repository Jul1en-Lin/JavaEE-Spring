package com.julien.blog.Utils;

import com.julien.blog.common.utils.Md5Util;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class Md5UtilsTest {

    @Test
    public void encrypt() {
        String password = "123456";
        System.out.println(Md5Util.encrypt(password));
    }
}
