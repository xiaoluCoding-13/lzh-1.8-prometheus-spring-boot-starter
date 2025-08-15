package com.lzh.prometheus.web;

import org.springframework.web.servlet.mvc.method.annotation.RequestBodyAdvice;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:07
 */
public interface CurrentRequetBodyResolver extends RequestBodyAdvice {

    default String getRequestBody() {
        return "";
    }

    void remove();
}
