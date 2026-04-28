package com.study.aistudy.ai;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @description: TODO
 */
@Configuration
public class AiCodeHelperServiceFactory {

    @Resource
    private ChatModel qwenChatModel;

    /**
     * @description: AiServices.create是利用反射创建了一个实现接口的代理对象，
     * 这个代理对象负责将String类型的用户消息转为UserMessage并调用ChatModel，
     * 再将AiMessage类型转换为String类型作为返回值
     * @param:
     * @return: com.study.aistudy.ai.AiCodeHelperService
     */
    @Bean
    public AiCodeHelperService aiCodeHelperService(){
        return AiServices.create(AiCodeHelperService.class, qwenChatModel);
    }

}
