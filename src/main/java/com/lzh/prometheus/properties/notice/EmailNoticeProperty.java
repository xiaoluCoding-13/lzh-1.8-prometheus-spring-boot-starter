package com.lzh.prometheus.properties.notice;

import com.lzh.prometheus.properties.enums.EmailTextTypeEnum;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:13
 */
@ConfigurationProperties(prefix = "prometheus.email")
public class EmailNoticeProperty {
    /**
     * 是否开启邮件通知
     */
    private boolean enabled = false;

    /**
     * 收件人
     */
    private String[] to;

    /**
     * 抄送
     */
    private String[] cc;

    /**
     * 密抄送
     */
    private String[] bcc;

    /**
     * 邮件的通知文本类型
     */
    private EmailTextTypeEnum emailTextTypeEnum = EmailTextTypeEnum.TEXT;

    /**
     * @return the enabled
     */
    public boolean isEnabled() {
        return enabled;
    }

    /**
     * @param enabled the enabled to set
     */
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * @return the to
     */
    public String[] getTo() {
        return to;
    }

    /**
     * @param to the to to set
     */
    public void setTo(String[] to) {
        this.to = to;
    }

    /**
     * @return the cc
     */
    public String[] getCc() {
        return cc;
    }

    /**
     * @param cc the cc to set
     */
    public void setCc(String[] cc) {
        this.cc = cc;
    }

    /**
     * @return the bcc
     */
    public String[] getBcc() {
        return bcc;
    }

    /**
     * @param bcc the bcc to set
     */
    public void setBcc(String[] bcc) {
        this.bcc = bcc;
    }

    /**
     * @return the emailTextType
     */
    public EmailTextTypeEnum getEmailTextType() {
        return emailTextTypeEnum;
    }

    /**
     * @param emailTextTypeEnum the emailTextType to set
     */
    public void setEmailTextType(EmailTextTypeEnum emailTextTypeEnum) {
        this.emailTextTypeEnum = emailTextTypeEnum;
    }
}
