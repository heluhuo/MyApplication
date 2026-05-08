package com.example.myapplication;

import java.util.Date;

/**
 * 新闻数据类
 */
public class News {
    private String title;      // 新闻标题
    private String description; // 新闻描述
    private Date publishTime;   // 发布时间
    private String url;         // 新闻链接

    public News(String title, String description, Date publishTime, String url) {
        this.title = title;
        this.description = description;
        this.publishTime = publishTime;
        this.url = url;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(Date publishTime) {
        this.publishTime = publishTime;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}