package com.smartreader.controller;

import com.smartreader.client.NlpClient;
import com.smartreader.dto.AnalysisRequestDto;
import com.smartreader.dto.AnalysisResponseDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class IntegrationController {

    private final NlpClient nlpClient;

    public IntegrationController(NlpClient nlpClient) {
        this.nlpClient = nlpClient;
    }

    @PostMapping("/analyze")
    public AnalysisResponseDto analyze(@RequestBody @Valid AnalysisRequestDto analysisRequestDto) {
        return nlpClient.analyzeText(analysisRequestDto);
    }

}
