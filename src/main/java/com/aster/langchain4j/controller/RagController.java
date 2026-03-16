package com.aster.langchain4j.controller;

import com.aster.langchain4j.service.RagService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RagController {

    private final RagService ragService;

    public RagController(RagService ragService) {
        this.ragService = ragService;
    }

    /**
     * 智能问答接口
     */
    @GetMapping("/rag/chat")
    public String chat(@RequestParam String question) {
        if (question == null || question.trim().isEmpty()) {
            return "请输入有效的问题！";
        }
        // 调用 RAG 服务
        return ragService.chat(question);
    }
}