package com.lzh.prometheus.properties.enums;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:38
 */
public enum ProjectEnviromentEnum {
    DEVELOP("dev"), TEST("test"), PREVIEW("pre"), RELEASE("release"), ROLLBACK("roll_back");

    private final String name;

    private ProjectEnviromentEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
