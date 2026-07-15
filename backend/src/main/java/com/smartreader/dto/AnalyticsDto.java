package com.smartreader.dto;

public class AnalyticsDto {
    private Integer totalCharacters;
    private Integer totalWordsCount;
    private Integer complexWordsCount;

    public Integer getTotalCharacters() {
        return totalCharacters;
    }

    public Integer getTotalWordsCount() {
        return totalWordsCount;
    }

    public Integer getComplexWordsCount() {
        return complexWordsCount;
    }

    public void setTotalWordsCount(Integer totalWordsCount) {
        this.totalWordsCount = totalWordsCount;
    }

    public void setTotalCharacters(Integer totalCharacters) {
        this.totalCharacters = totalCharacters;
    }

    public void setComplexWordsCount(Integer complexWordsCount) {
        this.complexWordsCount = complexWordsCount;
    }
}
