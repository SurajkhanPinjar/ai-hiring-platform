package com.aihiringplatform.resume.controller;

import com.aihiringplatform.resume.dto.ResumeResponse;
import com.aihiringplatform.resume.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping(value = "/upload", consumes = {"multipart/form-data"})
    public ResponseEntity<ResumeResponse> uploadResume(
            @RequestParam Long userId,
            @RequestPart MultipartFile file
    ) {
        return ResponseEntity.ok(
                resumeService.uploadResume(userId, file)
        );
    }

    @GetMapping("/{resumeId}")
    public ResponseEntity<ResumeResponse> getResumeById(
            @PathVariable Long resumeId
    ) {
        return ResponseEntity.ok(
                resumeService.getResumeById(resumeId)
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ResumeResponse>> getResumesByUser(
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(
                resumeService.getResumesByUser(userId)
        );
    }
}
