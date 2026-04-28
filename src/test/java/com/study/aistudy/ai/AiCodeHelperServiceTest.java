package com.study.aistudy.ai;

import com.study.aistudy.config.UserId;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AiCodeHelperServiceTest {
    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @Test
    void chat(){
        String result = aiCodeHelperService.chat(UserId.getId(), "您好");
        System.out.println(result);
    }

    @Test
    void chatWithMemory(){
        String result = aiCodeHelperService.chat(UserId.getId(), "您好,我是小柒");
        System.out.println(result);
        result = aiCodeHelperService.chat(UserId.getId(), "你好，我是谁？");
        System.out.println(result);
    }
}