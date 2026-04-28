package com.study.aistudy.ai;

import dev.langchain4j.service.SystemMessage;

/**
 * @description: TODO
 */
public interface AiCodeHelperService {

    @SystemMessage("${ai.code}")
    String chat(String userMessage);
}
