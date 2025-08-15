package com.lzh.prometheus.config.conditions;

import org.springframework.core.annotation.Order;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:51
 */
@Order(10)
public class OnExceptionNoticeContition extends PropertiesEnabledCondition {

    public OnExceptionNoticeContition() {
        super("prometheus.exceptionnotice.enabled", true);
    }

}
