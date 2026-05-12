
package com.aihiringplatform.ai.llm;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PromptTemplateService {

    public String buildResumeEvaluationPrompt(
            String jobDescription,
            String resumeText
    ) {

        log.info("Building resume evaluation prompt");

        return """
                You are an expert AI recruiter.

                Evaluate the following candidate resume against the provided job description.

                JOB DESCRIPTION:
                %s

                RESUME:
                %s

                Provide:
                1. Overall candidate evaluation
                2. Skill match analysis
                3. Strengths
                4. Weaknesses
                5. Recommended role
                6. Final score out of 100
                """.formatted(jobDescription, resumeText);
    }

    public String buildRagPrompt(
            String query,
            String context
    ) {

        log.info("Building RAG prompt");

        return """
                Use the following retrieved resume context to answer the query.

                CONTEXT:
                %s

                QUERY:
                %s

                Provide a concise and accurate response based only on the provided context.
                """.formatted(context, query);
    }
}
