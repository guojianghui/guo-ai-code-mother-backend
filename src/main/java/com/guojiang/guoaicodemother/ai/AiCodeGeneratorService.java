package com.guojiang.guoaicodemother.ai;

import com.guojiang.guoaicodemother.ai.mdoe.HtmlCodeResult;
import com.guojiang.guoaicodemother.ai.mdoe.MultiFileCodeResult;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import reactor.core.publisher.Flux;

public interface AiCodeGeneratorService {

    /**
     * 生成 HTML 代码
     *
     * @param userMessage 用户提示词
     * @return
     */
    @SystemMessage(fromResource = "prompt/codegen-html-system-prompt.txt")
    HtmlCodeResult generateHTMLCode(@UserMessage String userMessage);

    /**
     * 生成多文件代码
     *
     * @param userMessage 用户提示词
     * @return
     */
    @SystemMessage(fromResource = "prompt/codegen-multi-file-system-prompt.txt")
    MultiFileCodeResult generateMultiFileCode(@UserMessage String userMessage);

    /**
     * 生成 HTML 代码，流式输出
     *
     * @param userMessage 用户提示词
     * @return Flux 数据流
     */
    @SystemMessage(fromResource = "prompt/codegen-html-system-prompt.txt")
    Flux<String> generateHTMLCodeStreaming(@UserMessage String userMessage);

    /**
     * 生成多文件代码，流式输出
     *
     * @param userMessage 用户提示词
     * @return Flux 数据流
     */
    @SystemMessage(fromResource = "prompt/codegen-multi-file-system-prompt.txt")
    Flux<String> generateMultiFileCodeStreaming(@UserMessage String userMessage);
}
