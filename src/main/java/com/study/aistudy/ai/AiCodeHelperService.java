package com.study.aistudy.ai;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/**
 * @description: TODO
 */
public interface AiCodeHelperService {

    @SystemMessage("${ai.code}")
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);
}
