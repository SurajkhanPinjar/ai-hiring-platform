
package com.aihiringplatform.ai.kafka;

import com.aihiringplatform.ai.dto.ResumeProcessingRequest;
import com.aihiringplatform.ai.service.ResumeProcessingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeUploadedConsumer {

    private final ResumeProcessingService resumeProcessingService;

    @KafkaListener(
            topics = KafkaTopics.RESUME_UPLOADED_TOPIC,
            groupId = "ai-processing-group"
    )
    public void consumeResumeUploadedEvent(Map<String, Object> event) {

        try {

            log.info("Received resume uploaded event: {}", event);

            Long resumeId = Long.valueOf(event.get("resumeId").toString());
            Long userId = Long.valueOf(event.get("userId").toString());
            String fileName = event.get("fileName").toString();
            String fileUrl = event.get("fileUrl").toString();

            ResumeProcessingRequest request =
                    ResumeProcessingRequest.builder()
                            .resumeId(resumeId)
                            .userId(userId)
                            .fileName(fileName)
                            .fileUrl(fileUrl)
                            .model("mistral")
                            .generateEmbeddings(Boolean.TRUE)
                            .enableRag(Boolean.TRUE)
                            .build();

            resumeProcessingService.processResume(request);

            log.info(
                    "Resume AI processing triggered for resumeId: {}",
                    resumeId
            );

        } catch (Exception ex) {

            log.error(
                    "Failed to consume resume uploaded event",
                    ex
            );
        }
    }
}
