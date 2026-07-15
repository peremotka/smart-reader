package com.smartreader.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class AnalysisRequestDto {
    @NotBlank(message = "Text cannot be blank")
    @Size(max = 100000, message = "Text is too long. Max 100,000 characters allowed.")
    private String text;

    @Pattern(regexp = "^(A1|A2|B1|B2|C1|C2)$", message = "Invalid level. Must be A1, A2, B1, B2, C1, or C2")
    private String userLevel;

    public String getText() {
        return text;
    }

    public String getUserLevel() {
        return userLevel;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setUserLevel(String userLevel) {
        this.userLevel = userLevel;
    }
}
