package com.smartreader.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClient;

@Configuration
public class NlpClientConfig {

    @Value("${smart-reader.python-service-url}")
    private String pythonServiceUrl;

    @Bean
    public RestClient nlpRestClient(ObjectMapper objectMapper) {
        return RestClient.builder()
                .baseUrl(pythonServiceUrl)
                .messageConverters(converters -> {
                    converters.clear();
                    converters.add(new MappingJackson2HttpMessageConverter(objectMapper));
                })
                .build();
    }
}
