package com.smartreader.dto;

public class AnalysisRequestDto {
    private String text;
    private String user_level;

    public String getText() {
        return text;
    }

    public String getUser_level() {
        return user_level;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setUser_level(String user_level) {
        this.user_level = user_level;
    }
}
