
package com.aihiringplatform.ai.llm;

import com.aihiringplatform.ai.config.OllamaConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class OllamaLlmService {

    private final RestTemplate restTemplate;

    private final OllamaConfig ollamaConfig;

    public String generateResponse(String prompt) {

        try {

            log.info("Generating AI response using Ollama model");

            String endpoint =
                    ollamaConfig.getOllamaBaseUrl() + "/api/generate";

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", ollamaConfig.getOllamaModel());
            requestBody.put("prompt", prompt);
            requestBody.put("stream", false);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> requestEntity =
                    new HttpEntity<>(requestBody, headers);

            Map response = restTemplate.postForObject(
                    endpoint,
                    requestEntity,
                    Map.class
            );

            if (response != null && response.containsKey("response")) {

                String aiResponse = response.get("response").toString();

                log.info("AI response generated successfully");

                return aiResponse;
            }

            return "No AI response generated";

        } catch (Exception ex) {

            log.error("Failed to generate AI response", ex);

            return "Failed to generate AI response";
        }
    }
}
