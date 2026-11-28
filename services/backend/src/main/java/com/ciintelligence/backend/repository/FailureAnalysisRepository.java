package com.ciintelligence.backend.repository;

import com.ciintelligence.backend.entity.FailureAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FailureAnalysisRepository
        extends JpaRepository<FailureAnalysis, Long> {

    List<FailureAnalysis> findByCiRunIdOrderByAnalyzedAtDesc(Long ciRunId);
}