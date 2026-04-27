package com.gongkuancheng.personalblog;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
class PersonalBlogApplicationTests {
    private static final PasswordEncoder PASSWORD_ENCODER = new BCryptPasswordEncoder();
    
    @Test
    void contextLoads() {
        String rawPassword = "asd123456";
        System.out.println(PASSWORD_ENCODER.encode(rawPassword));
    }

}
