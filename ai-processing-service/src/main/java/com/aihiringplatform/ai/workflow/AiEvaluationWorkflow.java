
package com.aihiringplatform.ai.workflow;

import com.aihiringplatform.ai.dto.ResumeParsedDto;
import com.aihiringplatform.ai.dto.ResumeScoreDto;
import com.aihiringplatform.ai.embedding.EmbeddingService;
import com.aihiringplatform.ai.dto.EmbeddingRequest;
import com.aihiringplatform.ai.dto.EmbeddingResponse;
import com.aihiringplatform.ai.llm.ResumeScoringService;
import com.aihiringplatform.ai.vector.VectorStoreService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AiEvaluationWorkflow {

    private final EmbeddingService embeddingService;

    private final VectorStoreService vectorStoreService;

    private final ResumeScoringService resumeScoringService;

    public ResumeScoreDto executeWorkflow(
            Long resumeId,
            String jobDescription,
            ResumeParsedDto parsedResume
    ) {

        log.info(
                "Starting AI evaluation workflow for resumeId: {}",
                resumeId
        );

        List<String> chunks = chunkResume(parsedResume.getExtractedText());

        EmbeddingRequest embeddingRequest = EmbeddingRequest.builder()
                .resumeId(resumeId)
                .chunks(chunks)
                .model("mistral")
                .build();

        EmbeddingResponse embeddingResponse =
                embeddingService.generateEmbeddings(embeddingRequest);

        vectorStoreService.storeEmbeddings(embeddingResponse);

        ResumeScoreDto scoreDto = resumeScoringService.evaluateResume(
                resumeId,
                jobDescription,
                parsedResume
        );

        log.info(
                "AI evaluation workflow completed for resumeId: {}",
                resumeId
        );

        return scoreDto;
    }

    private List<String> chunkResume(String extractedText) {

        log.info("Chunking extracted resume text");

        return List.of(
                extractedText.substring(
                        0,
                        Math.min(extractedText.length(), 500)
                )
        );
    }
}
