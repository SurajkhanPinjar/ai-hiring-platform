package com.aihiringplatform.resume.service;

import com.aihiringplatform.resume.dto.ResumeResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ResumeService {

    ResumeResponse uploadResume(Long userId, MultipartFile file);

    ResumeResponse getResumeById(Long resumeId);

    List<ResumeResponse> getResumesByUser(Long userId);
}
