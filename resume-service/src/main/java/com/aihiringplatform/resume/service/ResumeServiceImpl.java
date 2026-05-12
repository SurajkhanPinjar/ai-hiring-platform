package com.aihiringplatform.resume.service;

import com.aihiringplatform.resume.dto.ResumeResponse;
import com.aihiringplatform.resume.entity.Resume;
import com.aihiringplatform.resume.entity.ResumeStatus;
import com.aihiringplatform.resume.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;

    @Override
    public ResumeResponse uploadResume(Long userId, MultipartFile file) {

        Resume resume = Resume.builder()
                .userId(userId)
                .fileName(file.getOriginalFilename())
                .fileUrl("uploads/resumes/" + file.getOriginalFilename())
                .status(ResumeStatus.UPLOADED)
                .uploadedAt(LocalDateTime.now())
                .build();

        Resume savedResume = resumeRepository.save(resume);

        return mapToResponse(savedResume);
    }

    @Override
    public ResumeResponse getResumeById(Long resumeId) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return mapToResponse(resume);
    }

    @Override
    public List<ResumeResponse> getResumesByUser(Long userId) {

        return resumeRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ResumeResponse mapToResponse(Resume resume) {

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
}
