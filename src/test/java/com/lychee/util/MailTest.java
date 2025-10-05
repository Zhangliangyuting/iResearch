package com.lychee.util;

import com.lychee.util.mail.MailClientUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MailTest {

    @Autowired
    private MailClientUtil mailClient;

    @Test
    public void testSendMail() {
        mailClient.sendMail("2685992805@qq.com", "Test", "Hello");
    }
}
