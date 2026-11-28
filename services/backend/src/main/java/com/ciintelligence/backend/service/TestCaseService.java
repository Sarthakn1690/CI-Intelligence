package com.ciintelligence.backend.service;

import com.ciintelligence.backend.entity.CIRun;
import com.ciintelligence.backend.entity.TestCase;
import com.ciintelligence.backend.repository.CIRunRepository;
import com.ciintelligence.backend.repository.TestCaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestCaseService {

    private final TestCaseRepository testCaseRepository;
    private final CIRunRepository ciRunRepository;

    public TestCaseService(
            TestCaseRepository testCaseRepository,
            CIRunRepository ciRunRepository) {
        this.testCaseRepository = testCaseRepository;
        this.ciRunRepository = ciRunRepository;
    }

    public TestCase createTestCase(TestCase testCase, Long ciRunId) {
        CIRun ciRun = ciRunRepository.findById(ciRunId)
                .orElseThrow(() -> new RuntimeException("CI Run not found"));

        testCase.setCiRun(ciRun);

        return testCaseRepository.save(testCase);
    }

    public List<TestCase> getTestsByRun(Long ciRunId) {
        return testCaseRepository.findByCiRunId(ciRunId);
    }
}
