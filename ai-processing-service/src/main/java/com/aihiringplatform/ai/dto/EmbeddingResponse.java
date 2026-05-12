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
public class EmbeddingResponse {

    private Long resumeId;

    private String model;

    private Integer chunkCount;

    private List<List<Double>> embeddings;

    private Boolean success;

    private String message;
}
