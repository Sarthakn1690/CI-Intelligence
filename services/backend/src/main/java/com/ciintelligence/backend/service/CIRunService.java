package com.ciintelligence.backend.service;

import com.ciintelligence.backend.entity.CIRun;
import com.ciintelligence.backend.entity.FailureAnalysis;
import com.ciintelligence.backend.entity.Project;
import com.ciintelligence.backend.repository.CIRunRepository;
import com.ciintelligence.backend.repository.FailureAnalysisRepository;
import com.ciintelligence.backend.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CIRunService {

    private final CIRunRepository ciRunRepository;
    private final ProjectRepository projectRepository;
    private final FailureAnalysisRepository failureAnalysisRepository;

    public CIRunService(
            CIRunRepository ciRunRepository,
            ProjectRepository projectRepository,
            FailureAnalysisRepository failureAnalysisRepository) {

        this.ciRunRepository = ciRunRepository;
        this.projectRepository = projectRepository;
        this.failureAnalysisRepository = failureAnalysisRepository;
    }

    public CIRun createRun(CIRun ciRun, Long projectId) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        ciRun.setProject(project);

        return ciRunRepository.save(ciRun);
    }

    public List<CIRun> getAllRuns() {
        return ciRunRepository.findAll();
    }

    public List<CIRun> getRunsByProject(Long projectId) {
        return ciRunRepository.findByProjectId(projectId);
    }

    public CIRun getRun(Long id) {
        return ciRunRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CI run not found"));
    }

    public FailureAnalysis saveAnalysis(
            Long runId,
            String label,
            double probability) {

        CIRun run = getRun(runId);

        FailureAnalysis analysis = new FailureAnalysis();
        analysis.setCiRun(run);
        analysis.setFailureCategory(label);
        analysis.setProbability(probability);

        return failureAnalysisRepository.save(analysis);
    }

    public List<FailureAnalysis> getAnalyses(Long runId) {
        return failureAnalysisRepository
                .findByCiRunIdOrderByAnalyzedAtDesc(runId);
    }
}