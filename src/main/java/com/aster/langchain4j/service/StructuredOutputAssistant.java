package com.aster.langchain4j.service;

import com.aster.langchain4j.dto.LearningReport;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface StructuredOutputAssistant {

    @SystemMessage("你是一位学习分析师。请根据用户的自我描述，生成一份结构化的学习报告。")
    LearningReport generateReport(@UserMessage String userDescription);
}
