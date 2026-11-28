CREATE TABLE test_cases (
    id BIGSERIAL PRIMARY KEY,
    ci_run_id BIGINT NOT NULL,
    test_name VARCHAR(255) NOT NULL,

    tes_com_count_decl_function DOUBLE PRECISION,
    tes_com_count_line DOUBLE PRECISION,
    tes_com_count_line_blank DOUBLE PRECISION,
    tes_com_count_line_code DOUBLE PRECISION,
    tes_com_count_stmt DOUBLE PRECISION,

    rec_last_failure_age DOUBLE PRECISION,
    rec_recent_fail_rate DOUBLE PRECISION,
    rec_recent_avg_exe_time DOUBLE PRECISION,
    rec_total_fail_rate DOUBLE PRECISION,

    cov_chn_score_sum DOUBLE PRECISION,
    cov_imp_score_sum DOUBLE PRECISION,

    cod_cov_com_c_count_line_code DOUBLE PRECISION,
    cod_cov_pro_c_commit_count DOUBLE PRECISION,
    cod_cov_chn_c_lines_added DOUBLE PRECISION,
    cod_cov_chn_c_lines_deleted DOUBLE PRECISION,

    det_cov_c_faults DOUBLE PRECISION,
    det_cov_imp_faults DOUBLE PRECISION,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_test_case_ci_run
        FOREIGN KEY (ci_run_id)
        REFERENCES ci_runs(id)
        ON DELETE CASCADE
);