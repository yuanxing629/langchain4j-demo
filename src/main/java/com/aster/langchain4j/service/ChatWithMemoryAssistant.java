package com.aster.langchain4j.service;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface ChatWithMemoryAssistant {

    @SystemMessage("你是一个友好的聊天机器人。请用自然、流畅的中文与用户交流。")
    String chat(@UserMessage String userMessage, @MemoryId String sessionId); // MemoryId 用于区分不同会话
}
