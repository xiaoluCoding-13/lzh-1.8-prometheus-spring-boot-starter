package com.lzh.prometheus.text;

import com.lzh.prometheus.pojos.PromethuesNotice;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:02
 */
public interface NoticeTextResolver <T extends PromethuesNotice> {

    public String resolve(T object);
}
