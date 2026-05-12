package com.aihiringplatform.ai.service;

import com.aihiringplatform.ai.dto.ResumeProcessingRequest;
import com.aihiringplatform.ai.dto.ResumeProcessingResponse;
import com.aihiringplatform.ai.dto.ResumeScoreDto;

public interface ResumeProcessingService {

    ResumeProcessingResponse processResume(
            ResumeProcessingRequest request
    );

    ResumeScoreDto generateResumeScore(Long resumeId);

    ResumeProcessingResponse getProcessingStatus(Long resumeId);
}
