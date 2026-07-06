package com.smartreader.controller;

import com.smartreader.client.NlpApiClient;
import com.smartreader.dto.AnalysisRequestDto;
import com.smartreader.dto.AnalysisResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class IntegrationController {

    private final NlpApiClient nlpApiClient;

    public IntegrationController(NlpApiClient nlpApiClient) {
        this.nlpApiClient = nlpApiClient;
    }

    @PostMapping("/ping")
    public String ping(@RequestBody String message) {
        System.out.println("Java got: " + message);
        return "OK from JAVA";
    }

    @PostMapping("/analyze")
    public ResponseEntity<AnalysisResponseDto> analyze(@RequestBody @Valid AnalysisRequestDto analysisRequestDto) {
        return nlpApiClient.
    }


}
