package com.aihiringplatform.resume.kafka.event;

import java.time.LocalDateTime;

public class ResumeUploadedEvent {
    private Long resumeId;
    private Long userId;
    private String fileName;
    private String filePath;
    private LocalDateTime uploadedAt;
}
