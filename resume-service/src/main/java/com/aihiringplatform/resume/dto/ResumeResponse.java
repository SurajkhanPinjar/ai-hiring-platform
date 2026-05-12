package com.aihiringplatform.resume.dto;

import com.aihiringplatform.resume.entity.ResumeStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeResponse {

    private Long id;

    private Long userId;

    private String fileName;

    private String fileUrl;

    private ResumeStatus status;

    private Double score;

    private LocalDateTime uploadedAt;
}
