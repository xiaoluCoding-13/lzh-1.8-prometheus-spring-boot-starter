package com.lzh.prometheus.message;

import com.lzh.prometheus.pojos.PromethuesNotice;
import com.taobao.api.ApiException;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:49
 */
@FunctionalInterface
public interface INoticeSendComponent<T extends PromethuesNotice> {

    public void send(T notice) throws ApiException;

}