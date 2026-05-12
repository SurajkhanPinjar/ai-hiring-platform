package com.aihiringplatform.ai.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "processed_resumes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProcessedResume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long resumeId;

    private Long userId;

    private String candidateName;

    private String email;

    private String phoneNumber;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String extractedText;

    private Double overallScore;

    private Double skillMatchScore;

    private Double experienceScore;

    private Double educationScore;

    @Column(columnDefinition = "TEXT")
    private String aiFeedback;

    private String recommendedRole;

    private String processingStatus;

    private Boolean embeddingsGenerated;

    private Boolean ragEnabled;

    private LocalDateTime processedAt;
}
