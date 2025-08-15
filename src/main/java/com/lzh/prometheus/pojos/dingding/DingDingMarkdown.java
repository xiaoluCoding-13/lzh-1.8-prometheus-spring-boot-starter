package com.lzh.prometheus.pojos.dingding;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:58
 */
public class DingDingMarkdown {
    private String title;

    private String text;

    public DingDingMarkdown(String title, String text) {
        this.title = title;
        this.text = text;
    }

    public DingDingMarkdown() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "DingDingMarkdown [title=" + title + ", text=" + text + "]";
    }
}
