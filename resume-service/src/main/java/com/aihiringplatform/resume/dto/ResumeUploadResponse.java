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
public class ResumeUploadResponse {

    private Long resumeId;

    private String fileName;

    private String fileUrl;

    private ResumeStatus status;

    private String message;

    private LocalDateTime uploadedAt;
}
