package com.ciintelligence.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ci_runs")
public class CIRun {

    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project; 

    @Column(nullable = false, length = 100)
    private String commitSha;

    @Column(length = 100)
    private String branch;

    @Column(length = 50)
    private String status;

    @Column(name = "workflow_name", length = 150)
    private String workflowName;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    @Column(name = "logs_text", columnDefinition = "TEXT")
    private String logsText;

    @Column(name = "diff_text", columnDefinition = "TEXT")
    private String diffText;

    @Column(name = "changed_files_text", columnDefinition = "TEXT")
    private String changedFilesText;


    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public CIRun() {}

    public Long getId() {
        return id;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public String getCommitSha() {
        return commitSha;
    }

    public void setCommitSha(String commitSha) {
        this.commitSha = commitSha;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getWorkflowName() {
        return workflowName;
    }

    public void setWorkflowName(String workflowName) {
        this.workflowName = workflowName;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getLogsText() {
    return logsText;
    }

    public void setLogsText(String logsText) {
        this.logsText = logsText;
    }

    public String getDiffText() {
        return diffText;
    }

    public void setDiffText(String diffText) {
        this.diffText = diffText;
    }

    public String getChangedFilesText() {
        return changedFilesText;
    }

    public void setChangedFilesText(String changedFilesText) {
        this.changedFilesText = changedFilesText;
    }
}
