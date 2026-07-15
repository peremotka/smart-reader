package com.smartreader.client;

import com.smartreader.dto.AnalysisRequestDto;
import com.smartreader.dto.AnalysisResponseDto;
import com.smartreader.exception.PythonServiceException;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class NlpApiClient {
    private final RestClient restClient;

    public NlpApiClient(RestClient nlpRestClient) {
        this.restClient = nlpRestClient;
    }

    public AnalysisResponseDto analyzeText(AnalysisRequestDto request) {
        return restClient.post()
                .uri("/analyze")
                .body(request)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                    throw new PythonServiceException("Invalid request sent to Python service");
                })
                .onStatus(HttpStatusCode::is5xxServerError, (req, res) -> {
                    throw new PythonServiceException("Python service returned an internal server error");
                })
                .body(AnalysisResponseDto.class);
    }
}
