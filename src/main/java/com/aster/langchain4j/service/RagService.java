package com.aster.langchain4j.service;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentByCharacterSplitter;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@Service
public class RagService {

    private final ChatModel chatModel;
    private final EmbeddingModel embeddingModel;

    private EmbeddingStore<TextSegment> embeddingStore;
    private ContentRetriever contentRetriever;

    public RagService(QwenChatModel qwenChatModel, EmbeddingModel embeddingModel) {
        this.chatModel = qwenChatModel;
        this.embeddingModel = embeddingModel;
    }


    @PostConstruct // 在 Bean 初始化后，加载文档并构建向量库
    public void init() {
        // 1. 加载文档
        Path path = Paths.get("src/main/resources/documents");
        List<Document> documents = FileSystemDocumentLoader.loadDocuments(path);

        // 2. 文本分块 (将大文档切分成小的文本段)
        DocumentSplitter splitter = new DocumentByCharacterSplitter(500, 50); // 每块500字符，重叠50字符
        List<TextSegment> allSegmentsFromCharSplitter = new ArrayList<>();
        for (Document doc : documents) {
            // 对每个文档进行分割，并收集所有片段
            List<TextSegment> segments = splitter.split(doc);
            allSegmentsFromCharSplitter.addAll(segments);
        }

        // 3. 生成向量并存储 (InMemoryEmbeddingStore 存储在内存中)
        this.embeddingStore = new InMemoryEmbeddingStore<>();
        for (TextSegment segment : allSegmentsFromCharSplitter) {
            embeddingStore.add(embeddingModel.embed(segment).content(), segment);
        }

        // 4. 创建内容检索器 (用于根据问题向量检索相关文档片段)
        this.contentRetriever = EmbeddingStoreContentRetriever.builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(embeddingModel)
                .maxResults(3) // 最多检索3个最相关的文档片段
                .minScore(0.7) // 相似度阈值，低于0.7的片段不返回
                .build();
    }

    /**
     * 根据用户问题，检索相关文档片段并生成答案
     */
    public String chat(String userQuestion) {
        RagChatAssistant aiService = AiServices.builder(RagChatAssistant.class) // 传入自定义接口
                .chatModel(chatModel) // 注入底层模型
                .contentRetriever(contentRetriever) // 注入检索器
                .build(); // 构建代理实例

        // 调用代理的 chat 方法，AiServices 会自动处理 RAG 逻辑
        return aiService.chat(userQuestion);
    }

}
