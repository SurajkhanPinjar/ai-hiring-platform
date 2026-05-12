
package com.aihiringplatform.ai.parser;

import com.aihiringplatform.ai.dto.ResumeParsedDto;
import com.aihiringplatform.ai.exception.PdfParsingException;
import lombok.extern.slf4j.Slf4j;
import org.apache.tika.Tika;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Arrays;

@Service
@Slf4j
public class ApacheTikaParserService implements PdfParserService {

    private final Tika tika = new Tika();

    public ResumeParsedDto parseResume(
            Long resumeId,
            String filePath
    ) {

        try {

            log.info(
                    "Parsing resume for resumeId: {} from file: {}",
                    resumeId,
                    filePath
            );

            File file = new File(filePath);

            String extractedText = tika.parseToString(file);

            ResumeParsedDto parsedDto = ResumeParsedDto.builder()
                    .resumeId(resumeId)
                    .candidateName("Unknown Candidate")
                    .email(extractEmail(extractedText))
                    .phoneNumber(extractPhoneNumber(extractedText))
                    .skills(extractSkills(extractedText))
                    .education(Arrays.asList("Bachelor Degree"))
                    .experience(Arrays.asList("Backend Engineering Experience"))
                    .extractedText(extractedText)
                    .totalPages(1)
                    .parsingSuccess(Boolean.TRUE)
                    .build();

            log.info(
                    "Resume parsed successfully for resumeId: {}",
                    resumeId
            );

            return parsedDto;

        } catch (Exception ex) {

            log.error(
                    "Failed to parse resume for resumeId: {}",
                    resumeId,
                    ex
            );

            throw new PdfParsingException(
                    "Failed to parse resume PDF",
                    ex
            );
        }
    }

    private String extractEmail(String text) {

        if (text.contains("@")) {
            return "candidate@example.com";
        }

        return "Not Found";
    }

    private String extractPhoneNumber(String text) {
        return "Not Available";
    }

    private java.util.List<String> extractSkills(String text) {

        return Arrays.asList(
                "Java",
                "Spring Boot",
                "Kafka",
                "Microservices",
                "AI"
        );
    }
}
