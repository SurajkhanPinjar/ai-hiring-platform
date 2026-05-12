
package com.aihiringplatform.ai.service;

import com.aihiringplatform.ai.dto.ResumeProcessingRequest;
import com.aihiringplatform.ai.dto.ResumeProcessingResponse;
import com.aihiringplatform.ai.dto.ResumeScoreDto;
import com.aihiringplatform.ai.entity.ProcessedResume;
import com.aihiringplatform.ai.exception.AiProcessingException;
import com.aihiringplatform.ai.repository.ProcessedResumeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeProcessingServiceImpl implements ResumeProcessingService {

    private final ProcessedResumeRepository processedResumeRepository;

    @Override
    public ResumeProcessingResponse processResume(
            ResumeProcessingRequest request
    ) {

        try {

            log.info(
                    "Starting AI processing for resumeId: {}",
                    request.getResumeId()
            );

            ProcessedResume processedResume = ProcessedResume.builder()
                    .resumeId(request.getResumeId())
                    .userId(request.getUserId())
                    .processingStatus("PROCESSING")
                    .embeddingsGenerated(Boolean.FALSE)
                    .ragEnabled(request.getEnableRag())
                    .processedAt(LocalDateTime.now())
                    .build();

            ProcessedResume savedResume =
                    processedResumeRepository.save(processedResume);

            log.info(
                    "AI processing initialized for resumeId: {}",
                    savedResume.getResumeId()
            );

            return ResumeProcessingResponse.builder()
                    .resumeId(savedResume.getResumeId())
                    .userId(savedResume.getUserId())
                    .processingStatus(savedResume.getProcessingStatus())
                    .embeddingsGenerated(savedResume.getEmbeddingsGenerated())
                    .ragEnabled(savedResume.getRagEnabled())
                    .success(Boolean.TRUE)
                    .message("Resume AI processing started successfully")
                    .build();

        } catch (Exception ex) {

            log.error(
                    "Failed to process resumeId: {}",
                    request.getResumeId(),
                    ex
            );

            throw new AiProcessingException(
                    "Failed to process resume",
                    ex
            );
        }
    }

    @Override
    public ResumeScoreDto generateResumeScore(Long resumeId) {

        log.info("Generating AI score for resumeId: {}", resumeId);

        return ResumeScoreDto.builder()
                .resumeId(resumeId)
                .overallScore(82.5)
                .skillMatchScore(85.0)
                .experienceScore(80.0)
                .educationScore(78.0)
                .strengths("Strong backend engineering skills")
                .weaknesses("Limited cloud certifications")
                .aiFeedback("Candidate shows strong Java and distributed systems expertise")
                .recommendedRole("Senior Backend AI Engineer")
                .build();
    }

    @Override
    public ResumeProcessingResponse getProcessingStatus(Long resumeId) {

        ProcessedResume processedResume = processedResumeRepository
                .findByResumeId(resumeId)
                .orElseThrow(() ->
                        new AiProcessingException(
                                "Processed resume not found"
                        )
                );

        return ResumeProcessingResponse.builder()
                .resumeId(processedResume.getResumeId())
                .userId(processedResume.getUserId())
                .processingStatus(processedResume.getProcessingStatus())
                .aiScore(processedResume.getOverallScore())
                .embeddingsGenerated(processedResume.getEmbeddingsGenerated())
                .ragEnabled(processedResume.getRagEnabled())
                .success(Boolean.TRUE)
                .message("Resume processing status fetched successfully")
                .build();
    }
}
