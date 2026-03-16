package com.aster.langchain4j.config;

import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatMemoryConfig {

    @Bean
    public InMemoryChatMemoryStore chatMemoryStore() {
        // 使用内存存储会话历史，生产环境可替换为 Redis、数据库等
        return new InMemoryChatMemoryStore();
    }

    @Bean
    public ChatMemoryProvider chatMemoryProvider(InMemoryChatMemoryStore chatMemoryStore) {
        return memoryId -> MessageWindowChatMemory.builder()
                .id(memoryId) // 设置会话id，用于隔离不同会话的记忆
                .maxMessages(10) // 保留最近10条消息（5轮对话）
                .chatMemoryStore(chatMemoryStore) // 使用上面定义的存储
                .build();
    }
}
