package com.smartreader.dto;

public class WordToLearnDto {
    private String word;
    private Integer count;
    private String level;

    public String getWord() {
        return word;
    }

    public Integer getCount() {
        return count;
    }

    public String getLevel() {
        return level;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}
