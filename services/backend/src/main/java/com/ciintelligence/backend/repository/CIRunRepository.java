package com.ciintelligence.backend.repository;

import com.ciintelligence.backend.entity.CIRun;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CIRunRepository extends JpaRepository<CIRun, Long> {

    List<CIRun> findByProjectId(Long projectId);
}