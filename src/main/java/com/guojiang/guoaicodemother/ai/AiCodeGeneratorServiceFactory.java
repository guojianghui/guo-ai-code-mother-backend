package com.guojiang.guoaicodemother.ai;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.guojiang.guoaicodemother.service.ChatHistoryService;
import dev.langchain4j.community.store.memory.chat.redis.RedisChatMemoryStore;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/**
 * AI 代码生成服务工厂
 */
@Configuration
@Slf4j
public class AiCodeGeneratorServiceFactory {

    @Resource
    private ChatModel chatModel;

    @Resource
    private StreamingChatModel streamingChatModel;

    @Resource
    private RedisChatMemoryStore redisChatMemoryStore;
    
    @Resource
    private ChatHistoryService chatHistoryService;

    /**
     * AI 服务实例 - Caffeine本地缓存
     * 缓存策略：
     * - 最大缓存 1000 个实例
     * - 写入后 30 分钟过期
     * - 访问后 10 分钟过期
     */
    private final Cache<Long, AiCodeGeneratorService> serviceCache = Caffeine.newBuilder()
            .maximumSize(1000)
            // 设置或修改后，30 分钟内不访问则移除
            .expireAfterWrite(30, TimeUnit.MINUTES)
            // 访问之后，10 分钟过期
            .expireAfterAccess(Duration.ofMinutes(10))
            .removalListener((key, value, cause) -> {
                log.debug("AI 服务实例被移除，：AppId：{}, 原因：{}", key, cause);
            })
            .build();

    /**
     * 根据 AppId 获取 AiService，实现对话记忆隔离
     *
     * @param appId
     * @return
     */
    public AiCodeGeneratorService getAiCodeGeneratorService(long appId) {
        return serviceCache.get(appId, this::createAiCodeGeneratorService);
    }

    /**
     * 根据 AppId 创建 AiService，实现对话记忆隔离
     *
     * @param appId
     * @return
     */
    private AiCodeGeneratorService createAiCodeGeneratorService(long appId) {
        log.info("为 AppId；{} 创建 AI 服务实例中...", appId);
        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.builder()
                // 根据 AppId 创建 chatMemory
                .id(appId)
                .chatMemoryStore(redisChatMemoryStore)
                .maxMessages(15)
                .build();
        // 从数据库中加载对话历史到对话记忆中
        chatHistoryService.loadChatHistoryToMemory(appId, chatMemory);
        return AiServices.builder(AiCodeGeneratorService.class)
                .chatModel(chatModel)
                .streamingChatModel(streamingChatModel)
                // 指定 chatMemory，实现对话记忆隔离
                .chatMemory(chatMemory)
                .build();
    }

    /**
     * 创建 AI 代码生成器服务
     *
     * @return
     */
    @Deprecated
    public AiCodeGeneratorService aiCodeGeneratorService() {
//        return AiServices.builder(AiCodeGeneratorService.class)
//                .chatModel(chatModel)
//                .streamingChatModel(streamingChatModel)
//                .build();
        return getAiCodeGeneratorService(0);
    }
}
