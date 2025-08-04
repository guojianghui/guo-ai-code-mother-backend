package com.guojiang.guoaicodemother.core.parser;

/**
 * 代码解析器策略接口（策略模式统一抽象接口）
 *
 * @param <T>
 * @author guojiang
 */
public interface CodeParserStrategy<T> {


    /**
     * 解析代码内容
     *
     * @param codeContent 原代码内容
     * @return
     */
    T parseCode(String codeContent);
}
