package com.aihiringplatform.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeParsedDto {

    private Long resumeId;

    private String candidateName;

    private String email;

    private String phoneNumber;

    private List<String> skills;

    private List<String> education;

    private List<String> experience;

    private String extractedText;

    private Integer totalPages;

    private Boolean parsingSuccess;
}
