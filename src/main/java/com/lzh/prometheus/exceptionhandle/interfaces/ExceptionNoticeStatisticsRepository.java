package com.lzh.prometheus.exceptionhandle.interfaces;

import com.lzh.prometheus.pojos.ExceptionNotice;
import com.lzh.prometheus.pojos.ExceptionStatistics;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:31
 */
public interface ExceptionNoticeStatisticsRepository {
    public ExceptionStatistics increaseOne(ExceptionNotice exceptionNotice);

    public void increaseShowOne(ExceptionStatistics exceptionStatistics);

    public void clear();
}
