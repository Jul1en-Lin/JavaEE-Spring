package com.julien.captcha;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringCaptchaApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void test() {
        CaptchaTest test = new CaptchaTest();
        test.test();
    }
}
