package com.smartreader.dto;

import java.util.List;

public class AnalysisResponseDto {
    private AnalyticsDto analytics;
    private List<WordToLearnDto> wordsToLearn;

    public AnalyticsDto getAnalytics() {
        return analytics;
    }

    public List<WordToLearnDto> getWordsToLearn() {
        return wordsToLearn;
    }

    public void setAnalytics(AnalyticsDto analytics) {
        this.analytics = analytics;
    }

    public void setWordsToLearn(List<WordToLearnDto> wordsToLearn) {
        this.wordsToLearn = wordsToLearn;
    }
}
