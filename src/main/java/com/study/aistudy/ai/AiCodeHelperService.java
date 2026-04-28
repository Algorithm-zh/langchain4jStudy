package com.study.aistudy.ai;

import com.study.aistudy.ai.guardrail.SafeInputGuardrail;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * @description: TODO
 */
@InputGuardrails({SafeInputGuardrail.class})
public interface AiCodeHelperService {

    @SystemMessage("${ai.code}")
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);

    //Prompt模式约束LLM的输出格式(框架会自动给我加prompt约束大模型的输出并将结构化数据放到我们的对象中)
    @SystemMessage("${ai.code}")
    Report chatForReport(String userMessage);

    //学习报告
    record Report(String name, List<String> suggestionList){}

    @SystemMessage("${ai.code}")
    Result<String> chatWithRag(String userMessage);

    // 返回流式结果
    @SystemMessage("${ai.code}")
    Flux<String> chatStream(@MemoryId int memoryId, @UserMessage String userMessage);
}
