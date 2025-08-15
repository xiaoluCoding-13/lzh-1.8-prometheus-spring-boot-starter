package com.lzh.prometheus.config.conditions;

import org.springframework.core.annotation.Order;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:52
 */
@Order(0)
public class PrometheusEnabledCondition extends PropertiesEnabledCondition {

    public PrometheusEnabledCondition() {
        super("prometheus.enabled", true);
    }

}
