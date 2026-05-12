package com.aihiringplatform.ai.controller;

import com.aihiringplatform.ai.dto.RagQueryRequest;
import com.aihiringplatform.ai.dto.RagQueryResponse;
import com.aihiringplatform.ai.dto.ResumeProcessingRequest;
import com.aihiringplatform.ai.dto.ResumeProcessingResponse;
import com.aihiringplatform.ai.dto.ResumeScoreDto;
import com.aihiringplatform.ai.rag.RagService;
import com.aihiringplatform.ai.service.ResumeProcessingService;
import com.aihiringplatform.ai.workflow.ResumeProcessingWorkflow;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
@Slf4j
public class AiProcessingController {

    private final ResumeProcessingWorkflow resumeProcessingWorkflow;

    private final ResumeProcessingService resumeProcessingService;

    private final RagService ragService;

    @PostMapping("/process")
    public ResponseEntity<ResumeProcessingResponse> processResume(
            @RequestBody ResumeProcessingRequest request
    ) {

        log.info(
                "Received AI processing request for resumeId: {}",
                request.getResumeId()
        );

        ResumeProcessingResponse response =
                resumeProcessingWorkflow.executeWorkflow(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{resumeId}")
    public ResponseEntity<ResumeProcessingResponse> getProcessingStatus(
            @PathVariable Long resumeId
    ) {

        log.info(
                "Fetching processing status for resumeId: {}",
                resumeId
        );

        ResumeProcessingResponse response =
                resumeProcessingService.getProcessingStatus(resumeId);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/score/{resumeId}")
    public ResponseEntity<ResumeScoreDto> getResumeScore(
            @PathVariable Long resumeId
    ) {

        log.info(
                "Fetching AI score for resumeId: {}",
                resumeId
        );

        ResumeScoreDto scoreDto =
                resumeProcessingService.generateResumeScore(resumeId);

        return ResponseEntity.ok(scoreDto);
    }

    @PostMapping("/rag/query")
    public ResponseEntity<RagQueryResponse> processRagQuery(
            @RequestBody RagQueryRequest request
    ) {

        log.info(
                "Received RAG query for resumeId: {}",
                request.getResumeId()
        );

        RagQueryResponse response =
                ragService.processRagQuery(request);

        return ResponseEntity.ok(response);
    }
}
