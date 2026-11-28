package com.ciintelligence.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "failure_analyses")
public class FailureAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ci_run_id", nullable = false)
    private CIRun ciRun;

    @Column(name = "failure_category", nullable = false, length = 100)
    private String failureCategory;

    @Column(nullable = false)
    private double probability;

    @Column(name = "analyzed_at", nullable = false)
    private LocalDateTime analyzedAt;

    @PrePersist
    protected void onCreate() {
        analyzedAt = LocalDateTime.now();
    }

    public FailureAnalysis() {}

    public Long getId() { return id; }

    public CIRun getCiRun() { return ciRun; }

    public void setCiRun(CIRun ciRun) { this.ciRun = ciRun; }

    public String getFailureCategory() { return failureCategory; }

    public void setFailureCategory(String failureCategory) {
        this.failureCategory = failureCategory;
    }

    public double getProbability() { return probability; }

    public void setProbability(double probability) {
        this.probability = probability;
    }

    public LocalDateTime getAnalyzedAt() { return analyzedAt; }
}