package com.guojiang.guoaicodemother.model.enums;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 历史消息类型枚举
 */
@Getter
public enum ChatHistoryMessageTypeEnum {

    USER("用户", "user"),
    AI("AI", "ai");

    private final String text;

    private final String value;

    ChatHistoryMessageTypeEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 根据 Value 获取枚举值
     *
     * @param value
     * @return
     */
    public static ChatHistoryMessageTypeEnum getEnumByValue(String value) {
        if (StrUtil.isBlank(value)) return null;
        for (ChatHistoryMessageTypeEnum chatHistoryMessageTypeEnum : ChatHistoryMessageTypeEnum.values()) {
            if (chatHistoryMessageTypeEnum.value.equals(value))
                return chatHistoryMessageTypeEnum;
        }
        return null;
    }
}
