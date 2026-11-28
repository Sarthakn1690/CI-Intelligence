package com.ciintelligence.backend.controller;

import com.ciintelligence.backend.entity.TestCase;
import com.ciintelligence.backend.service.TestCaseService;
import com.ciintelligence.backend.entity.CIRun;
import com.ciintelligence.backend.service.CIRunService;
import com.ciintelligence.backend.service.MLClient;
import com.ciintelligence.backend.service.TestPrioritizationClient;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;bocker 

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/runs")
public class CIRunController {

    private final CIRunService ciRunService;
    private final MLClient mlClient;
    private final TestPrioritizationClient testPrioritizationClient;
    private final TestCaseService testCaseService;

    public CIRunController(
        CIRunService ciRunService,
        MLClient mlClient,
        TestPrioritizationClient testPrioritizationClient,
        TestCaseService testCaseService) {

        this.ciRunService = ciRunService;
        this.mlClient = mlClient;
        this.testPrioritizationClient = testPrioritizationClient;
        this.testCaseService = testCaseService;
    }
   
    @PostMapping
    public ResponseEntity<CIRun> createRun(
            @RequestBody CIRun ciRun,
            @RequestParam Long projectId) {
        return ResponseEntity.ok(
                ciRunService.createRun(ciRun, projectId)
        );
    }

    @GetMapping
    public ResponseEntity<List<CIRun>> getAllRuns() {
        return ResponseEntity.ok(ciRunService.getAllRuns());
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<CIRun>> getRunsByProject(
            @PathVariable Long projectId) {
        return ResponseEntity.ok(
                ciRunService.getRunsByProject(projectId)
        );
    }
    
    @PostMapping("/{id}/analyze")
    public ResponseEntity<Object> analyzeRun(@PathVariable Long id) {

        CIRun run = ciRunService.getRun(id);

        Object result = mlClient.predict(run);

        if (result instanceof java.util.Map<?, ?> response) {

            Object predictions = response.get("predictions");

            if (predictions instanceof java.util.List<?> list) {

                for (Object prediction : list) {

                    if (prediction instanceof java.util.Map<?, ?> p) {

                        String label = String.valueOf(p.get("label"));
                        double probability =
                                Double.parseDouble(
                                        String.valueOf(p.get("probability"))
                                );

                        ciRunService.saveAnalysis(
                                id,
                                label,
                                probability
                        );
                    }
                }
            }
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}/analysis")
    public ResponseEntity<?> getAnalysis(@PathVariable Long id) {
        return ResponseEntity.ok(
            ciRunService.getAnalyses(id)
         );
    }

    @PostMapping("/{id}/prioritize")
    public ResponseEntity<Object> prioritizeTests(@PathVariable Long id) {

    ciRunService.getRun(id);

    List<TestCase> testCases = testCaseService.getTestsByRun(id);

    List<Map<String, Object>> tests = testCases.stream()
            .map(testCase -> {
                Map<String, Object> test = new HashMap<>();
                test.put("Test", testCase.getTestName());
                test.putAll(testCase.getFeatures());
                return test;
            })
            .toList();

    return ResponseEntity.ok(
            testPrioritizationClient.prioritize(tests)
        );
    }
}