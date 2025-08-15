package com.lzh.prometheus.text.markdown;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:05
 */
public enum TableAlignment {

    LEFT(":-"), RIGHT("-:"), CENTER(":-:");

    private final String value;

    public String getValue() {
        return value;
    }

    private TableAlignment(String value) {
        this.value = value;
    }

}