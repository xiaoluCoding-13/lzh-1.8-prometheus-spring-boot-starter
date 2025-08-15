package com.lzh.prometheus.properties.enums;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:10
 */
public enum EmailTextTypeEnum {

    TEXT("text");

    private final String value;

    public String getValue() {
        return value;
    }

    private EmailTextTypeEnum(String value) {
        this.value = value;
    }

}