package com.omer.aiqa;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Component
public class OllamaClient {

    private final RestClient restClient;
    private final String model;

    public OllamaClient(RestClient ollamaRestClient, @Value("${ollama.model}") String model) {
        this.restClient = ollamaRestClient;
        this.model = model;
    }

    public String generate(String prompt) {
        try {
            OllamaResponse result = restClient.post()
                    .uri("/api/generate")
                    .body(new OllamaRequest(model, prompt, false))
                    .retrieve()
                    .body(OllamaResponse.class);
            return result == null ? "" : result.response().trim();
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Ollama unavailable: " + e.getMessage());
        }
    }
}
