package com.study.aistudy.ai;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import jakarta.annotation.Resource;
import org.jspecify.annotations.NonNull;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Component
public class PersistentChatMemoryStore implements ChatMemoryStore {

    private static final String CHAT_MEMORY_KEY = "chat_memory:";

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        String key = CHAT_MEMORY_KEY + memoryId;
        Set<String> jsonMessages = stringRedisTemplate.opsForZSet().range(key, 0, -1);

        if (jsonMessages == null || jsonMessages.isEmpty()) {
            return new ArrayList<>();
        }

        List<ChatMessage> messages = new ArrayList<>();
        for (String json : jsonMessages) {
            try {
                ChatMessage message = ChatMessageDeserializer.messageFromJson(json);
                messages.add(message);
            } catch (Exception e) {
                throw new RuntimeException("反序列化失败", e);
            }
        }
        return messages;
    }

    @Override
    public void updateMessages(Object memoryId, @NonNull List<ChatMessage> messages) {
        String key = CHAT_MEMORY_KEY + memoryId;

        // 1. 【核心修改】在 Java 内存中裁剪列表，只保留最新的 20 条
        int maxSize = 20;
        List<ChatMessage> messagesToSave = messages;

        if (messages.size() > maxSize) {
            // subList 是左闭右开，所以取 size - 20 到 size
            messagesToSave = messages.subList(messages.size() - maxSize, messages.size());
        }

        // 2. 删除旧数据（全量覆盖模式）
        stringRedisTemplate.delete(key);

        double score = System.currentTimeMillis();
        for (ChatMessage message : messagesToSave) {
            try {
                String json = ChatMessageSerializer.messageToJson(message);
                stringRedisTemplate.opsForZSet().add(key, json, score);
                score += 0.001; // 保证顺序
            } catch (Exception e) {
                throw new RuntimeException("序列化失败", e);
            }
        }
    }

    @Override
    public void deleteMessages(Object memoryId) {
        stringRedisTemplate.delete(CHAT_MEMORY_KEY + memoryId);
    }
}