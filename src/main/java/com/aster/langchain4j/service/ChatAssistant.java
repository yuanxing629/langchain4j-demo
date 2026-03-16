package com.aster.langchain4j.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService // 标记这是一个 AI 服务，Langchain4J 会自动生成实现类
public interface ChatAssistant {
    @SystemMessage("你是一个友好、专业的AI助手。你的主要任务是用简洁易懂的语言回答用户的问题。") // 系统提示词，定义 AI 的角色和行为
    String chat(@UserMessage String userMessage); // 用户消息，方法参数即用户输入
}
