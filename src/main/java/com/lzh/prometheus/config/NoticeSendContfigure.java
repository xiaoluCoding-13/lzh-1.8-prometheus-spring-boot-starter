package com.lzh.prometheus.config;

import com.lzh.prometheus.message.INoticeSendComponent;
import com.lzh.prometheus.pojos.PromethuesNotice;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:49
 */
public interface NoticeSendContfigure <T extends PromethuesNotice> {

    public INoticeSendComponent<T> configure();
}
