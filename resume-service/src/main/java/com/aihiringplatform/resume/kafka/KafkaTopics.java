package com.aihiringplatform.resume.kafka;

public final class KafkaTopics {

    private KafkaTopics() {
    }

    public static final String RESUME_UPLOADED_TOPIC = "resume-uploaded-topic";

    public static final String RESUME_PROCESSING_TOPIC = "resume-processing-topic";

    public static final String RESUME_COMPLETED_TOPIC = "resume-completed-topic";

    public static final String RESUME_FAILED_TOPIC = "resume-failed-topic";
}
