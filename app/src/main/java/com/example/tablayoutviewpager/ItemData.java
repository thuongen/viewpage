package com.example.tablayoutviewpager;

public class ItemData {
    private String title;
    private int imageResId;

    public ItemData(String title, int imageResId) {
        this.title = title;
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public int getImageResId() {
        return imageResId;
    }
}