package com.aihiringplatform.ai.embedding;

import com.aihiringplatform.ai.dto.EmbeddingRequest;
import com.aihiringplatform.ai.dto.EmbeddingResponse;

public interface EmbeddingService {

    EmbeddingResponse generateEmbeddings(
            EmbeddingRequest request
    );
}
