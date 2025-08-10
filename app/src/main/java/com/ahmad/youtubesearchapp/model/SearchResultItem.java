package com.ahmad.youtubesearchapp.model;

import com.google.gson.annotations.SerializedName;

public class SearchResultItem {
    @SerializedName("id")
    private VideoId id;

    @SerializedName("snippet")
    private Snippet snippet;

    public VideoId getId() { return id; }
    public Snippet getSnippet() { return snippet; }
}