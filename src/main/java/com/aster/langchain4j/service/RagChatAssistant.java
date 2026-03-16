package com.aster.langchain4j.service;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface RagChatAssistant {
    String chat(@UserMessage String message);
}
