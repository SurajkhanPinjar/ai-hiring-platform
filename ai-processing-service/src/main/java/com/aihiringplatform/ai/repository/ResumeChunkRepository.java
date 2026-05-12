package com.aihiringplatform.ai.repository;

import com.aihiringplatform.ai.entity.ResumeChunk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumeChunkRepository
        extends JpaRepository<ResumeChunk, Long> {

    List<ResumeChunk> findByResumeId(Long resumeId);

    List<ResumeChunk> findByEmbedded(Boolean embedded);

    List<ResumeChunk> findByResumeIdOrderByChunkIndexAsc(Long resumeId);
}
