package com.aster.langchain4j.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface CareerCoach {
    // 从 resources 目录下的文件读取系统提示词
    @SystemMessage(fromResource = "/system-prompt.txt")
    String coach(@UserMessage String userQuestion, @V("current_date") String currentDate);
}
