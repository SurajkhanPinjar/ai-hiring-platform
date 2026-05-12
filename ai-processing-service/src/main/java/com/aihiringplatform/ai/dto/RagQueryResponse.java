package com.aihiringplatform.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RagQueryResponse {

    private Long resumeId;

    private String query;

    private List<String> retrievedChunks;

    private String generatedResponse;

    private Integer retrievedChunkCount;

    private Boolean success;

    private String model;
}
