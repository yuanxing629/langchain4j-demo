package com.aster.langchain4j.controller;

import com.aster.langchain4j.service.ChatWithMemoryAssistant;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatMemoryController {

    private final ChatWithMemoryAssistant chatAssistant;

    public ChatMemoryController(ChatWithMemoryAssistant chatAssistant) {
        this.chatAssistant = chatAssistant;
    }

    @GetMapping("/chat/memory")
    public String chatWithMemory(@RequestParam String message, @RequestParam String sessionId) {
        // sessionId 用于标识同一个会话，例如可以使用UUID或用户ID
        return chatAssistant.chat(message, sessionId);
    }
}
