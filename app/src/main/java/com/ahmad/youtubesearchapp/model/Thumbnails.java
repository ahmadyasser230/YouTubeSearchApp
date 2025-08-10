package com.ahmad.youtubesearchapp.model;

import com.google.gson.annotations.SerializedName;

public class Thumbnails {
    @SerializedName("high")
    private ThumbnailSize high;

    @SerializedName("medium")
    private ThumbnailSize medium;

    @SerializedName("default")
    private ThumbnailSize defaultThumbnail;

    public ThumbnailSize getHigh() { return high; }
    public ThumbnailSize getMedium() { return medium; }
    public ThumbnailSize getDefault() { return defaultThumbnail; }
}