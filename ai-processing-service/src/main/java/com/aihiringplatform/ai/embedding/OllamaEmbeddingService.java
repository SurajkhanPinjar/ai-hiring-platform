
package com.aihiringplatform.ai.embedding;

import com.aihiringplatform.ai.config.OllamaConfig;
import com.aihiringplatform.ai.dto.EmbeddingRequest;
import com.aihiringplatform.ai.dto.EmbeddingResponse;
import com.aihiringplatform.ai.exception.EmbeddingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class OllamaEmbeddingService implements EmbeddingService {

    private final RestTemplate restTemplate;

    private final OllamaConfig ollamaConfig;

    @Override
    public EmbeddingResponse generateEmbeddings(
            EmbeddingRequest request
    ) {

        try {

            log.info(
                    "Generating embeddings for resumeId: {}",
                    request.getResumeId()
            );

            List<List<Double>> embeddings = new ArrayList<>();

            for (String chunk : request.getChunks()) {

                List<Double> embedding = generateEmbedding(chunk);
                embeddings.add(embedding);
            }

            log.info(
                    "Generated {} embeddings for resumeId: {}",
                    embeddings.size(),
                    request.getResumeId()
            );

            return EmbeddingResponse.builder()
                    .resumeId(request.getResumeId())
                    .model(request.getModel())
                    .chunkCount(request.getChunks().size())
                    .embeddings(embeddings)
                    .success(Boolean.TRUE)
                    .message("Embeddings generated successfully")
                    .build();

        } catch (Exception ex) {

            log.error(
                    "Failed to generate embeddings for resumeId: {}",
                    request.getResumeId(),
                    ex
            );

            throw new EmbeddingException(
                    "Failed to generate embeddings",
                    ex
            );
        }
    }

    private List<Double> generateEmbedding(String text) {

        try {

            String endpoint =
                    ollamaConfig.getOllamaBaseUrl() + "/api/embeddings";

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", ollamaConfig.getOllamaModel());
            requestBody.put("prompt", text);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> requestEntity =
                    new HttpEntity<>(requestBody, headers);

            Map response = restTemplate.postForObject(
                    endpoint,
                    requestEntity,
                    Map.class
            );

            if (response != null && response.containsKey("embedding")) {

                List<?> rawEmbedding =
                        (List<?>) response.get("embedding");

                List<Double> embedding = rawEmbedding.stream()
                        .map(value -> ((Number) value).doubleValue())
                        .toList();

                return embedding;
            }

            return List.of();

        } catch (Exception ex) {

            log.error("Failed to generate embedding", ex);

            throw new EmbeddingException(
                    "Embedding generation failed",
                    ex
            );
        }
    }
}
