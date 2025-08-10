package com.ahmad.youtubesearchapp.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SearchResponse {
    @SerializedName("items")
    private List<SearchResultItem> items;

    public List<SearchResultItem> getItems() {
        return items;
    }
}