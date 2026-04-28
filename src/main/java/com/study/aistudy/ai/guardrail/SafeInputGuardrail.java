package com.study.aistudy.ai.guardrail;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.guardrail.InputGuardrail;
import dev.langchain4j.guardrail.InputGuardrailResult;

import java.util.Set;

/**
 * @description: 护轨，说白了就是拦截器
 */
public class SafeInputGuardrail implements InputGuardrail {

    // 敏感词集合
    private static final Set<String> sensitiveWords = Set.of("kill", "evil");

    /**
     * @description: 检查用户输入是否安全
     * @param: userMessage
     * @return: dev.langchain4j.guardrail.InputGuardrailResult
     */
    @Override
    public InputGuardrailResult validate(UserMessage userMessage) {
        // 获取用户输入并转换为小写以确保大小写不敏感
        String inputText = userMessage.singleText().toLowerCase();
        // 使用正则表达式分割文本为单词
        String[] words = inputText.split("\\W+");
        for (String word : words) {
            if(sensitiveWords.contains(word)){
                return fatal("输入包含敏感词: " + word);
            }
        }
        return success();
    }
}
