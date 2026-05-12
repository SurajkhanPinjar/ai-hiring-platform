package com.aihiringplatform.ai.workflow;

import com.aihiringplatform.ai.dto.ResumeParsedDto;
import com.aihiringplatform.ai.dto.ResumeProcessingRequest;
import com.aihiringplatform.ai.dto.ResumeProcessingResponse;
import com.aihiringplatform.ai.dto.ResumeScoreDto;
import com.aihiringplatform.ai.llm.ResumeScoringService;
import com.aihiringplatform.ai.parser.PdfParserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeProcessingWorkflow {

    private final PdfParserService pdfParserService;

    private final AiEvaluationWorkflow aiEvaluationWorkflow;

    private final ResumeScoringService resumeScoringService;

    public ResumeProcessingResponse executeWorkflow(
            ResumeProcessingRequest request
    ) {

        log.info(
                "Starting complete resume processing workflow for resumeId: {}",
                request.getResumeId()
        );

        ResumeParsedDto parsedResume = pdfParserService.parseResume(
                request.getResumeId(),
                request.getFileUrl()
        );

        ResumeScoreDto scoreDto = aiEvaluationWorkflow.executeWorkflow(
                request.getResumeId(),
                request.getJobDescription(),
                parsedResume
        );

        log.info(
                "Resume processing workflow completed for resumeId: {}",
                request.getResumeId()
        );

        return ResumeProcessingResponse.builder()
                .resumeId(request.getResumeId())
                .userId(request.getUserId())
                .processingStatus("COMPLETED")
                .aiScore(scoreDto.getOverallScore())
                .summary(scoreDto.getAiFeedback())
                .embeddingsGenerated(Boolean.TRUE)
                .ragEnabled(request.getEnableRag())
                .success(Boolean.TRUE)
                .message("Resume processed successfully")
                .build();
    }
}
