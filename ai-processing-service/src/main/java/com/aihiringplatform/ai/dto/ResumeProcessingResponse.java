package com.aihiringplatform.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeProcessingResponse {

    private Long resumeId;

    private Long userId;

    private String processingStatus;

    private Double aiScore;

    private String summary;

    private Boolean embeddingsGenerated;

    private Boolean ragEnabled;

    private Boolean success;

    private String message;
}
