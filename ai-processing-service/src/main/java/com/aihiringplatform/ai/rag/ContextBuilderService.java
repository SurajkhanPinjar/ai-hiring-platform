package com.aihiringplatform.ai.rag;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ContextBuilderService {

    public String buildContext(List<String> retrievedChunks) {

        log.info(
                "Building RAG context from {} chunks",
                retrievedChunks.size()
        );

        StringBuilder contextBuilder = new StringBuilder();

        for (String chunk : retrievedChunks) {

            contextBuilder
                    .append(chunk)
                    .append("\n\n");
        }

        String context = contextBuilder.toString().trim();

        log.info(
                "RAG context built successfully with length: {}",
                context.length()
        );

        return context;
    }
}
