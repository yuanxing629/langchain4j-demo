# langchain4j-demo

## 一、基础

### 1 环境搭建

使用 JDK 21 + Spring Boot 3.5.11，添加 langchain4j 依赖：

```xml
<!-- LangChain4j 核心库 -->
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j</artifactId>
    <version>1.10.0</version>
</dependency>
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-spring-boot-starter</artifactId>
    <version>1.10.0-beta18</version>
</dependency>
<!-- 集成阿里云通义千问 (DashScope) -->
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-community-dashscope-spring-boot-starter</artifactId>
    <version>1.10.0-beta18</version>
</dependency>

<!-- RAG 相关依赖 -->
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-easy-rag</artifactId>
    <version>1.10.0-beta18</version>
</dependency>
```

并在`application.properties` 中配置 chat-model ：`qwen-max` 以及 embedding-model：`text-embedding-v3` ，以及api-key。

### 2 核心概念

常用注解：

1. `@AiService` ：写在一个接口上，标记这是一个 AI 服务，**Langchain4J 会自动生成实现类**。

2. `@UserMessage` ：用户消息，即输入给llm的话。String 类型

3. `@SystemMessage` ：系统提示词，可用来定义 AI 的角色和行为
   1. 属性`fromResource` ：从 resources 目录下的文件读取系统提示词

4. `@MemoryId` ：用于区分不同的会话

## 二、进阶

### 1 提示词管理

可以把提示词移到外部文件，方便管理，`/src/resources/xxx.txt` 。配合`fromResource` 注解使用。

### 2 会话记忆

通过 `@MemoryId` 实现

### 3 结构化输出

让 LLM 返回 json 等结构化数据，便于程序处理。

这里使用 record 来记录。

## 三、实战

#### 1 rag入门

`RagService` 中，使用`@PostConstruct` 写一个`init()` 方法，在 Bean 初始化后，加载文档并构建向量库。

随后利用代理，根据用户问题，检索相关文档片段并生成答案。

### 2 文档处理

上述的`init()` 方法中实现：

1. 先传入文档路径，加载文档列表`List<Document> documents` 
2. 遍历 documents ，对每一个文档进行分割，并收集所有片段。
3. 利用 embeddingModel 把片段进行向量化，并存入内存中：InMemoryEmbeddingStore
4. 创建内容检索器 (用于根据问题向量检索相关文档片段)

### 3 智能问答

基于私有文档的精准问答系统。

