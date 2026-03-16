package com.aster.langchain4j.controller;

import com.aster.langchain4j.service.ChatAssistant;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatAssistant chatAssistant;

    // 构造器注入，Spring 自动注入 ChatAssistant 的实现
    public ChatController(ChatAssistant chatAssistant) {
        this.chatAssistant = chatAssistant;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam(value = "message", defaultValue = "你好") String message) {
        return chatAssistant.chat(message);
    }
}
