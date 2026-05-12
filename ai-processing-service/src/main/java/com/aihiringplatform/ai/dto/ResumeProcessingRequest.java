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
public class ResumeProcessingRequest {

    private Long resumeId;

    private Long userId;

    private String fileName;

    private String fileUrl;

    private String jobDescription;

    private String model;

    private Boolean generateEmbeddings;

    private Boolean enableRag;
}
