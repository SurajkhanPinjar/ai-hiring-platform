package com.aihiringplatform.resume.dto;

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
public class ResumeScoreResponse {

    private Long resumeId;

    private Double overallScore;

    private Double skillMatchScore;

    private Double experienceScore;

    private Double educationScore;

    private List<String> matchedSkills;

    private List<String> missingSkills;

    private String aiFeedback;
}
