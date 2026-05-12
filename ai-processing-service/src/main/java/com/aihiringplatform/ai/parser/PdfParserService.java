package com.aihiringplatform.ai.parser;

import com.aihiringplatform.ai.dto.ResumeParsedDto;

public interface PdfParserService {

    ResumeParsedDto parseResume(
            Long resumeId,
            String filePath
    );
}
