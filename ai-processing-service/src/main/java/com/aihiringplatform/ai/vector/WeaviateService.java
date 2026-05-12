
package com.aihiringplatform.ai.vector;

import com.aihiringplatform.ai.config.WeaviateConfig;
import com.aihiringplatform.ai.dto.EmbeddingResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class WeaviateService {

    private final RestTemplate weaviateRestTemplate;

    private final WeaviateConfig weaviateConfig;

    public void storeEmbeddings(EmbeddingResponse response) {

        try {

            log.info(
                    "Storing embeddings in Weaviate for resumeId: {}",
                    response.getResumeId()
            );

            List<List<Double>> embeddings = response.getEmbeddings();

            for (int i = 0; i < embeddings.size(); i++) {

                storeSingleEmbedding(
                        response.getResumeId(),
                        i,
                        embeddings.get(i)
                );
            }

            log.info(
                    "Successfully stored {} embeddings in Weaviate",
                    embeddings.size()
            );

        } catch (Exception ex) {

            log.error(
                    "Failed to store embeddings in Weaviate",
                    ex
            );
        }
    }

    private void storeSingleEmbedding(
            Long resumeId,
            Integer chunkIndex,
            List<Double> embedding
    ) {

        String endpoint =
                weaviateConfig.getWeaviateBaseUrl() + "/v1/objects";

        Map<String, Object> properties = new HashMap<>();
        properties.put("resumeId", resumeId);
        properties.put("chunkIndex", chunkIndex);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("class", "ResumeEmbedding");
        requestBody.put("properties", properties);
        requestBody.put("vector", embedding);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(weaviateConfig.getWeaviateApiKey());

        HttpEntity<Map<String, Object>> requestEntity =
                new HttpEntity<>(requestBody, headers);

        weaviateRestTemplate.postForObject(
                endpoint,
                requestEntity,
                String.class
        );
    }
}
