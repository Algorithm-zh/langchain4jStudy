package com.study.aistudy.ai;

import com.study.aistudy.ai.tools.InterviewQuestionTool;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

/**
 * @description: TODO
 */
@Configuration
public class AiCodeHelperServiceFactory {

    @Resource
    private ChatModel qwenChatModel;

    @Resource
    private ChatMemoryStore chatMemoryStore;

    @Resource
    private ContentRetriever contentRetriever;

    @Resource
    private McpToolProvider mcpToolProvider;

    @Resource
    private StreamingChatModel qwenStreamingChatModel;

    /**
     * @description: AiServices.create是利用反射创建了一个实现接口的代理对象，
     * 这个代理对象负责将String类型的用户消息转为UserMessage并调用ChatModel，
     * 再将AiMessage类型转换为String类型作为返回值
     * @param:
     * @return: com.study.aistudy.ai.AiCodeHelperService
     */
    @Bean
    public AiCodeHelperService aiCodeHelperService() {
        // 会话记忆，最多保存10条消息
        UUID uuid = UUID.randomUUID();
        ChatMemory chatMemory = MessageWindowChatMemory.builder()
                .id(uuid)
                .maxMessages(10)
                .chatMemoryStore(chatMemoryStore)
                .build();

        AiCodeHelperService aiCodecHelperService = AiServices.builder(AiCodeHelperService.class)
                .chatModel(qwenChatModel)
                .streamingChatModel(qwenStreamingChatModel)
                .chatMemoryProvider(memoryId -> chatMemory)
                .contentRetriever(contentRetriever) // rag检索增强生成
                .tools(new InterviewQuestionTool()) //工具调用
                .toolProvider(mcpToolProvider) //mcp 工具调用
                .build();

        return aiCodecHelperService;
    }
}

