package com.study.aistudy.ai;

import com.study.aistudy.config.UserId;
import dev.langchain4j.service.Result;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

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

    @Test
    void chatForReport() {
        String userMessage = "您好，我是小柒，请帮我指定ai学习报告";
        AiCodeHelperService.Report report = aiCodeHelperService.chatForReport(userMessage);
        System.out.println(report);
    }

    @Test
    void chatWithRag(){
        Result<String> result = aiCodeHelperService.chatWithRag("图像组计划是什么？");
        System.out.println(result.sources());
        System.out.println(result.content());
    }

    @Test
    void chatWithTools(){
        String result = aiCodeHelperService.chat(UserId.getId(), "有哪些常见的计算机网络面试题");
        System.out.println(result);
    }

}