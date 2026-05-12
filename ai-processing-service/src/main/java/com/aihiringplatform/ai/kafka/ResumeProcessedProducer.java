package com.aihiringplatform.ai.kafka;

import com.aihiringplatform.ai.dto.ResumeProcessingResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeProcessedProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishResumeCompletedEvent(
            ResumeProcessingResponse response
    ) {

        log.info(
                "Publishing resume completed event for resumeId: {}",
                response.getResumeId()
        );

        kafkaTemplate.send(
                KafkaTopics.RESUME_COMPLETED_TOPIC,
                response
        );
    }

    public void publishResumeFailedEvent(
            ResumeProcessingResponse response
    ) {

        log.error(
                "Publishing resume failed event for resumeId: {}",
                response.getResumeId()
        );

        kafkaTemplate.send(
                KafkaTopics.RESUME_FAILED_TOPIC,
                response
        );
    }

    public void publishEmbeddingGeneratedEvent(
            ResumeProcessingResponse response
    ) {

        log.info(
                "Publishing embedding generated event for resumeId: {}",
                response.getResumeId()
        );

        kafkaTemplate.send(
                KafkaTopics.EMBEDDING_GENERATED_TOPIC,
                response
        );
    }
}
