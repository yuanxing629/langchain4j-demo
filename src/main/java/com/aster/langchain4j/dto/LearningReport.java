package com.aster.langchain4j.dto;

public record LearningReport(
        String level,        // 学习阶段：初级/中级/高级
        String[] strengths,  // 优势领域
        String[] weaknesses, // 需要改进的领域
        String nextStep      // 下一步学习建议
) {
}
