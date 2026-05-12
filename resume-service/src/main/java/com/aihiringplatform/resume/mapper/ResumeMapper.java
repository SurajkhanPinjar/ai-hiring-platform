package com.aihiringplatform.resume.mapper;

import com.aihiringplatform.resume.dto.ResumeEventDto;
import com.aihiringplatform.resume.dto.ResumeResponse;
import com.aihiringplatform.resume.dto.ResumeUploadResponse;
import com.aihiringplatform.resume.entity.Resume;

public final class ResumeMapper {

    private ResumeMapper() {
    }

    public static ResumeResponse toResumeResponse(Resume resume) {

        return ResumeResponse.builder()
                .id(resume.getId())
                .userId(resume.getUserId())
                .fileName(resume.getFileName())
                .fileUrl(resume.getFileUrl())
                .status(resume.getStatus())
                .score(resume.getScore())
                .uploadedAt(resume.getUploadedAt())
                .build();
    }

    public static ResumeUploadResponse toUploadResponse(Resume resume) {

        return ResumeUploadResponse.builder()
                .resumeId(resume.getId())
                .fileName(resume.getFileName())
                .fileUrl(resume.getFileUrl())
                .status(resume.getStatus())
                .message("Resume uploaded successfully")
                .uploadedAt(resume.getUploadedAt())
                .build();
    }

    public static ResumeEventDto toResumeEventDto(Resume resume) {

        return ResumeEventDto.builder()
                .resumeId(resume.getId())
                .userId(resume.getUserId())
                .fileName(resume.getFileName())
                .fileUrl(resume.getFileUrl())
                .status(resume.getStatus())
                .uploadedAt(resume.getUploadedAt())
                .build();
    }
}
