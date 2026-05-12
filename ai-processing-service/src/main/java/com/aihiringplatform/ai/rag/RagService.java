
package com.aihiringplatform.ai.rag;

import com.aihiringplatform.ai.dto.RagQueryRequest;
import com.aihiringplatform.ai.dto.RagQueryResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RagService {

    private final ContextBuilderService contextBuilderService;

    public RagQueryResponse processRagQuery(
            RagQueryRequest request
    ) {

        log.info(
                "Processing RAG query for resumeId: {}",
                request.getResumeId()
        );

        List<String> retrievedChunks = retrieveRelevantChunks(request);

        String context =
                contextBuilderService.buildContext(retrievedChunks);

        String generatedResponse = generateAiResponse(
                request.getQuery(),
                context
        );

        return RagQueryResponse.builder()
                .resumeId(request.getResumeId())
                .query(request.getQuery())
                .retrievedChunks(retrievedChunks)
                .generatedResponse(generatedResponse)
                .retrievedChunkCount(retrievedChunks.size())
                .success(Boolean.TRUE)
                .model(request.getModel())
                .build();
    }

    private List<String> retrieveRelevantChunks(
            RagQueryRequest request
    ) {

        log.info(
                "Retrieving top {} chunks for resumeId: {}",
                request.getTopK(),
                request.getResumeId()
        );

        List<String> chunks = new ArrayList<>();

        chunks.add("Candidate has 5 years of Java backend experience.");
        chunks.add("Worked extensively with Kafka and microservices.");
        chunks.add("Experience in AI systems and distributed architecture.");

        return chunks;
    }

    private String generateAiResponse(
            String query,
            String context
    ) {

        log.info("Generating AI response for query: {}", query);

        return "Based on the retrieved resume context, the candidate shows strong backend engineering and distributed systems expertise.";
    }
}
