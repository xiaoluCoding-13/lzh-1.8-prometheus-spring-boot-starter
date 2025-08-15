package com.lzh.prometheus.properties;

import com.lzh.prometheus.properties.enums.ProjectEnviromentEnum;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:37
 */
@ConfigurationProperties(prefix = "prometheus")
public class PromethreusNoticeProperties {

    /**
     * 是否开启异常通知
     */
    private boolean enabled = false;

    /**
     * 异常工程名
     */
    @Value("${prometheus.project-name:${spring.application.name:project}}")
    private String projectName;

    /**
     * 工程的发布环境，主要分为5个：开发环境、测试环境、预发环境、正式环境与回滚环境
     */
    private ProjectEnviromentEnum projectEnviromentEnum = ProjectEnviromentEnum.DEVELOP;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public ProjectEnviromentEnum getProjectEnviroment() {
        return projectEnviromentEnum;
    }

    public void setProjectEnviroment(ProjectEnviromentEnum projectEnviromentEnum) {
        this.projectEnviromentEnum = projectEnviromentEnum;
    }
}
