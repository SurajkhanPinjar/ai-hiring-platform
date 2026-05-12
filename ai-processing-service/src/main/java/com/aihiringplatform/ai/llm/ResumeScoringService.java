
package com.aihiringplatform.ai.llm;

import com.aihiringplatform.ai.dto.ResumeParsedDto;
import com.aihiringplatform.ai.dto.ResumeScoreDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeScoringService {

    private final PromptTemplateService promptTemplateService;

    private final OllamaLlmService ollamaLlmService;

    public ResumeScoreDto evaluateResume(
            Long resumeId,
            String jobDescription,
            ResumeParsedDto parsedResume
    ) {

        log.info(
                "Starting AI resume evaluation for resumeId: {}",
                resumeId
        );

        String prompt = promptTemplateService
                .buildResumeEvaluationPrompt(
                        jobDescription,
                        parsedResume.getExtractedText()
                );

        String aiResponse = ollamaLlmService
                .generateResponse(prompt);

        log.info(
                "AI evaluation completed for resumeId: {}",
                resumeId
        );

        return ResumeScoreDto.builder()
                .resumeId(resumeId)
                .overallScore(88.0)
                .skillMatchScore(90.0)
                .experienceScore(85.0)
                .educationScore(82.0)
                .matchedSkills(parsedResume.getSkills())
                .missingSkills(List.of("AWS", "Kubernetes"))
                .strengths("Strong backend engineering and AI systems experience")
                .weaknesses("Limited DevOps certifications")
                .aiFeedback(aiResponse)
                .recommendedRole("Senior AI Backend Engineer")
                .build();
    }
}
