package com.lzh.prometheus.exceptionhandle.event;

import com.lzh.prometheus.exceptionhandle.interfaces.ExceptionNoticeStatisticsRepository;
import com.lzh.prometheus.message.INoticeSendComponent;
import com.lzh.prometheus.pojos.ExceptionNotice;
import com.lzh.prometheus.pojos.ExceptionStatistics;
import com.lzh.prometheus.properties.exception.ExceptionNoticeFrequencyStrategy;
import com.taobao.api.ApiException;
import org.springframework.context.ApplicationListener;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:30
 */
public abstract class AbstractNoticeSendListener implements ApplicationListener<ExceptionNoticeEvent> {

    private final ExceptionNoticeFrequencyStrategy exceptionNoticeFrequencyStrategy;

    private final ExceptionNoticeStatisticsRepository exceptionNoticeStatisticsRepository;

    private final List<INoticeSendComponent<ExceptionNotice>> noticeSendComponents;

    /**
     * @param exceptionNoticeFrequencyStrategy
     * @param exceptionNoticeStatisticsRepository
     * @param noticeSendComponents
     */
    public AbstractNoticeSendListener(ExceptionNoticeFrequencyStrategy exceptionNoticeFrequencyStrategy,
                                      ExceptionNoticeStatisticsRepository exceptionNoticeStatisticsRepository,
                                      List<INoticeSendComponent<ExceptionNotice>> noticeSendComponents) {
        this.exceptionNoticeFrequencyStrategy = exceptionNoticeFrequencyStrategy;
        this.exceptionNoticeStatisticsRepository = exceptionNoticeStatisticsRepository;
        this.noticeSendComponents = noticeSendComponents;
    }

    /**
     * @return the exceptionNoticeFrequencyStrategy
     */
    public ExceptionNoticeFrequencyStrategy getExceptionNoticeFrequencyStrategy() {
        return exceptionNoticeFrequencyStrategy;
    }

    /**
     * @return the exceptionNoticeStatisticsRepository
     */
    public ExceptionNoticeStatisticsRepository getExceptionNoticeStatisticsRepository() {
        return exceptionNoticeStatisticsRepository;
    }

    public void send(ExceptionNotice notice) {
        ExceptionStatistics statistics = exceptionNoticeStatisticsRepository.increaseOne(notice);
        if (stratergyCheck(statistics, exceptionNoticeFrequencyStrategy)) {
            notice.setShowCount(statistics.getShowCount().longValue());
            notice.setCreateTime(LocalDateTime.now());
            noticeSendComponents.forEach(x -> {
                try {
                    x.send(notice);
                } catch (ApiException e) {
                    e.printStackTrace();
                }
            });
            exceptionNoticeStatisticsRepository.increaseShowOne(statistics);
        }
    }

    protected boolean stratergyCheck(ExceptionStatistics exceptionStatistics,
                                     ExceptionNoticeFrequencyStrategy exceptionNoticeFrequencyStrategy) {
        if (exceptionStatistics.isFirstCreated()) {
            exceptionStatistics.setFirstCreated(false);
            return true;
        }
        boolean flag = false;
        switch (exceptionNoticeFrequencyStrategy.getFrequencyType()) {
            case TIMEOUT:
                Duration dur = Duration.between(exceptionStatistics.getNoticeTime(), LocalDateTime.now());
                flag = exceptionNoticeFrequencyStrategy.getNoticeTimeInterval().compareTo(dur) < 0;
            case SHOWCOUNT:
                flag = exceptionStatistics.getShowCount().longValue() - exceptionStatistics.getLastNoticedCount()
                        .longValue() > exceptionNoticeFrequencyStrategy.getNoticeShowCount().longValue();
        }
        return flag;
    }

}