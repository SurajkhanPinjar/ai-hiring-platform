package com.aihiringplatform.ai.vector;

import com.aihiringplatform.ai.dto.EmbeddingResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class VectorStoreService {

    private final WeaviateService weaviateService;

    public void storeEmbeddings(EmbeddingResponse response) {

        log.info(
                "Storing embeddings for resumeId: {}",
                response.getResumeId()
        );

        weaviateService.storeEmbeddings(response);

        log.info(
                "Embeddings stored successfully for resumeId: {}",
                response.getResumeId()
        );
    }
}
