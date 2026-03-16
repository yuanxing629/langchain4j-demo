package com.aster.langchain4j.controller;

import com.aster.langchain4j.dto.LearningReport;
import com.aster.langchain4j.service.StructuredOutputAssistant;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StructuredOutputController {

    private final StructuredOutputAssistant structuredAssistant;

    public StructuredOutputController(StructuredOutputAssistant structuredAssistant) {
        this.structuredAssistant = structuredAssistant;
    }

    @GetMapping("/report")
    public LearningReport generateReport(@RequestParam String description) {
        return structuredAssistant.generateReport(description);
    }
}
