package com.ciintelligence.backend.repository;

import com.ciintelligence.backend.entity.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestCaseRepository extends JpaRepository<TestCase, Long> {

    List<TestCase> findByCiRunId(Long ciRunId);
}