package com.example.assignment2;

import java.io.Serializable;

public class contant implements Serializable {
    private int imagview;
    private int textview;
    public   static final String CONTENT_SCREAN="contentscrean";

    public contant(int textview, int imagview) {
        this.textview = textview;
        this.imagview = imagview;
    }

    public int getImagview() {
        return imagview;
    }

    public void setImagview(int imagview) {
        this.imagview = imagview;
    }

    public int getTextview() {
        return textview;
    }

    public void setTextview(int textview) {
        this.textview = textview;
    }
}
