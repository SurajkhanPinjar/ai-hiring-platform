package com.aihiringplatform.resume.kafka;

import com.aihiringplatform.resume.dto.ResumeEventDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishResumeUploadedEvent(ResumeEventDto eventDto) {

        log.info("Publishing resume uploaded event for resumeId: {}", eventDto.getResumeId());

        kafkaTemplate.send(
                KafkaTopics.RESUME_UPLOADED_TOPIC,
                eventDto
        );
    }

    public void publishResumeProcessingEvent(ResumeEventDto eventDto) {

        log.info("Publishing resume processing event for resumeId: {}", eventDto.getResumeId());

        kafkaTemplate.send(
                KafkaTopics.RESUME_PROCESSING_TOPIC,
                eventDto
        );
    }

    public void publishResumeCompletedEvent(ResumeEventDto eventDto) {

        log.info("Publishing resume completed event for resumeId: {}", eventDto.getResumeId());

        kafkaTemplate.send(
                KafkaTopics.RESUME_COMPLETED_TOPIC,
                eventDto
        );
    }

    public void publishResumeFailedEvent(ResumeEventDto eventDto) {

        log.info("Publishing resume failed event for resumeId: {}", eventDto.getResumeId());

        kafkaTemplate.send(
                KafkaTopics.RESUME_FAILED_TOPIC,
                eventDto
        );
    }
}
