package com.study.aistudy.ai;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * @description: TODO
 */
@Service
@Slf4j
public class AiCodeHelper {

    @Resource
    private ChatModel qwenChatModel;

    @Value("${ai.code}")
    private String systemMessage;


    /**
     * @description: 基础用户消息+系统提示词
     * @param: message
     * @return: java.lang.String
     */
    public String chat(String message){
        SystemMessage system = SystemMessage.from(systemMessage);
        UserMessage userMessage = UserMessage.from(message);
        ChatResponse chatResponse = qwenChatModel.chat(system, userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI输出：" + aiMessage);
        return aiMessage.toString();
    }

    /**
     * @description: 自定义用户消息
     * @param: message
     * @return: java.lang.String
     */
    public String chatWithMessage(UserMessage message){
        ChatResponse chatResponse = qwenChatModel.chat(message);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI输出：" + aiMessage);
        return aiMessage.toString();
    }
}
