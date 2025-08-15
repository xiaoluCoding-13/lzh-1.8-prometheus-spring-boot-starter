package com.lzh.prometheus.httpclient;

import com.lzh.prometheus.pojos.dingding.DingDingNotice;
import com.lzh.prometheus.pojos.dingding.DingDingResult;
import com.taobao.api.ApiException;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:56
 */
@FunctionalInterface
public interface DingdingHttpClient {

    DingDingResult doSend(DingDingNotice notice) throws ApiException;

}
