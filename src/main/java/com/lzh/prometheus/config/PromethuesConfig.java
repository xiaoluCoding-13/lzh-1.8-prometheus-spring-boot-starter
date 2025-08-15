package com.lzh.prometheus.config;

import com.lzh.prometheus.config.conditions.PrometheusEnabledCondition;
import com.lzh.prometheus.properties.PromethreusNoticeProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:50
 */
@Configuration
@Conditional(PrometheusEnabledCondition.class)
@EnableConfigurationProperties(PromethreusNoticeProperties.class)
public class PromethuesConfig {
}
