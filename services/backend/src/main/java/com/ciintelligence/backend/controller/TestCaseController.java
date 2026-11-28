package com.ciintelligence.backend.controller;

import com.ciintelligence.backend.entity.TestCase;
import com.ciintelligence.backend.service.TestCaseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test-cases")
public class TestCaseController {

    private final TestCaseService testCaseService;

    public TestCaseController(TestCaseService testCaseService) {
        this.testCaseService = testCaseService;
    }

    @PostMapping("/run/{ciRunId}")
    public ResponseEntity<TestCase> createTestCase(
            @PathVariable Long ciRunId,
            @RequestBody TestCase testCase) {

        return ResponseEntity.ok(
                testCaseService.createTestCase(testCase, ciRunId)
        );
    }

    @GetMapping("/run/{ciRunId}")
    public ResponseEntity<List<TestCase>> getTestsByRun(
            @PathVariable Long ciRunId) {

        return ResponseEntity.ok(
                testCaseService.getTestsByRun(ciRunId)
        );
    }
}
