package com.ahmad.youtubesearchapp.model;

public class VideoItem {
    private String videoId;
    private String title;
    private String description;
    private String publishedAt;
    private String channelTitle;
    private String thumbnailUrl;

    public VideoItem(String videoId, String title, String description, String publishedAt, String channelTitle, String thumbnailUrl) {
        this.videoId = videoId;
        this.title = title;
        this.description = description;
        this.publishedAt = publishedAt;
        this.channelTitle = channelTitle;
        this.thumbnailUrl = thumbnailUrl;
    }

    // Getters
    public String getVideoId() { return videoId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getPublishedAt() { return publishedAt; }
    public String getChannelTitle() { return channelTitle; }
    public String getThumbnailUrl() { return thumbnailUrl; }
}