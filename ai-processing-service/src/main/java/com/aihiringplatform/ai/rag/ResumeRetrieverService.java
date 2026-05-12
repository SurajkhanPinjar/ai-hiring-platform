
package com.aihiringplatform.ai.rag;

import com.aihiringplatform.ai.entity.ResumeChunk;
import com.aihiringplatform.ai.repository.ResumeChunkRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeRetrieverService {

    private final ResumeChunkRepository resumeChunkRepository;

    public List<String> retrieveResumeChunks(Long resumeId) {

        log.info(
                "Retrieving resume chunks for resumeId: {}",
                resumeId
        );

        List<ResumeChunk> chunks =
                resumeChunkRepository
                        .findByResumeIdOrderByChunkIndexAsc(resumeId);

        List<String> retrievedChunks = chunks
                .stream()
                .map(ResumeChunk::getChunkText)
                .toList();

        log.info(
                "Retrieved {} chunks for resumeId: {}",
                retrievedChunks.size(),
                resumeId
        );

        return retrievedChunks;
    }
}
