package com.aihiringplatform.resume.repository;

import com.aihiringplatform.resume.entity.Resume;
import com.aihiringplatform.resume.entity.ResumeStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    List<Resume> findByUserId(Long userId);

    List<Resume> findByStatus(ResumeStatus status);
}
