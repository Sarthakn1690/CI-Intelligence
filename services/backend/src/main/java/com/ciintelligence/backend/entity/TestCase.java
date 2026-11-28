package com.ciintelligence.backend.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "test_cases")
public class TestCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ci_run_id", nullable = false)
    private CIRun ciRun;

    @Column(name = "test_name", nullable = false)
    private String testName;

    @Column(name = "tes_com_count_decl_function")
    private Double tesComCountDeclFunction;

    @Column(name = "tes_com_count_line")
    private Double tesComCountLine;

    @Column(name = "tes_com_count_line_blank")
    private Double tesComCountLineBlank;

    @Column(name = "tes_com_count_line_code")
    private Double tesComCountLineCode;

    @Column(name = "tes_com_count_stmt")
    private Double tesComCountStmt;

    @Column(name = "rec_last_failure_age")
    private Double recLastFailureAge;

    @Column(name = "rec_recent_fail_rate")
    private Double recRecentFailRate;

    @Column(name = "rec_recent_avg_exe_time")
    private Double recRecentAvgExeTime;

    @Column(name = "rec_total_fail_rate")
    private Double recTotalFailRate;

    @Column(name = "cov_chn_score_sum")
    private Double covChnScoreSum;

    @Column(name = "cov_imp_score_sum")
    private Double covImpScoreSum;

    @Column(name = "cod_cov_com_c_count_line_code")
    private Double codCovComCCountLineCode;

    @Column(name = "cod_cov_pro_c_commit_count")
    private Double codCovProCCommitCount;

    @Column(name = "cod_cov_chn_c_lines_added")
    private Double codCovChnCLinesAdded;

    @Column(name = "cod_cov_chn_c_lines_deleted")
    private Double codCovChnCLinesDeleted;

    @Column(name = "det_cov_c_faults")
    private Double detCovCFaults;

    @Column(name = "det_cov_imp_faults")
    private Double detCovImpFaults;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "features", columnDefinition = "jsonb")
    private Map<String, Object> features;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public CIRun getCiRun() {
        return ciRun;
    }

    public void setCiRun(CIRun ciRun) {
        this.ciRun = ciRun;
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public Double getTesComCountDeclFunction() {
        return tesComCountDeclFunction;
    }

    public void setTesComCountDeclFunction(Double value) {
        this.tesComCountDeclFunction = value;
    }

    public Double getTesComCountLine() {
        return tesComCountLine;
    }

    public void setTesComCountLine(Double value) {
        this.tesComCountLine = value;
    }

    public Double getTesComCountLineBlank() {
        return tesComCountLineBlank;
    }

    public void setTesComCountLineBlank(Double value) {
        this.tesComCountLineBlank = value;
    }

    public Double getTesComCountLineCode() {
        return tesComCountLineCode;
    }

    public void setTesComCountLineCode(Double value) {
        this.tesComCountLineCode = value;
    }

    public Double getTesComCountStmt() {
        return tesComCountStmt;
    }

    public void setTesComCountStmt(Double value) {
        this.tesComCountStmt = value;
    }

    public Double getRecLastFailureAge() {
        return recLastFailureAge;
    }

    public void setRecLastFailureAge(Double value) {
        this.recLastFailureAge = value;
    }

    public Double getRecRecentFailRate() {
        return recRecentFailRate;
    }

    public void setRecRecentFailRate(Double value) {
        this.recRecentFailRate = value;
    }

    public Double getRecRecentAvgExeTime() {
        return recRecentAvgExeTime;
    }

    public void setRecRecentAvgExeTime(Double value) {
        this.recRecentAvgExeTime = value;
    }

    public Double getRecTotalFailRate() {
        return recTotalFailRate;
    }

    public void setRecTotalFailRate(Double value) {
        this.recTotalFailRate = value;
    }

    public Double getCovChnScoreSum() {
        return covChnScoreSum;
    }

    public void setCovChnScoreSum(Double value) {
        this.covChnScoreSum = value;
    }

    public Double getCovImpScoreSum() {
        return covImpScoreSum;
    }

    public void setCovImpScoreSum(Double value) {
        this.covImpScoreSum = value;
    }

    public Double getCodCovComCCountLineCode() {
        return codCovComCCountLineCode;
    }

    public void setCodCovComCCountLineCode(Double value) {
        this.codCovComCCountLineCode = value;
    }

    public Double getCodCovProCCommitCount() {
        return codCovProCCommitCount;
    }

    public void setCodCovProCCommitCount(Double value) {
        this.codCovProCCommitCount = value;
    }

    public Double getCodCovChnCLinesAdded() {
        return codCovChnCLinesAdded;
    }

    public void setCodCovChnCLinesAdded(Double value) {
        this.codCovChnCLinesAdded = value;
    }

    public Double getCodCovChnCLinesDeleted() {
        return codCovChnCLinesDeleted;
    }

    public void setCodCovChnCLinesDeleted(Double value) {
        this.codCovChnCLinesDeleted = value;
    }

    public Double getDetCovCFaults() {
        return detCovCFaults;
    }

    public void setDetCovCFaults(Double value) {
        this.detCovCFaults = value;
    }

    public Double getDetCovImpFaults() {
        return detCovImpFaults;
    }

    public void setDetCovImpFaults(Double value) {
        this.detCovImpFaults = value;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Map<String, Object> getFeatures() {
        return features;
    }

    public void setFeatures(Map<String, Object> features) {
        this.features = features;
    }
}