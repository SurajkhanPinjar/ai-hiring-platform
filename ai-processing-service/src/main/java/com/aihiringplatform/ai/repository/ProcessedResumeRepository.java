package com.aihiringplatform.ai.repository;

import com.aihiringplatform.ai.entity.ProcessedResume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProcessedResumeRepository
        extends JpaRepository<ProcessedResume, Long> {

    Optional<ProcessedResume> findByResumeId(Long resumeId);

    List<ProcessedResume> findByUserId(Long userId);

    List<ProcessedResume> findByProcessingStatus(String processingStatus);
}
