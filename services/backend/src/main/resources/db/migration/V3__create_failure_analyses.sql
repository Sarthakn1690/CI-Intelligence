CREATE TABLE failure_analyses (
    id BIGSERIAL PRIMARY KEY,
    ci_run_id BIGINT NOT NULL,
    failure_category VARCHAR(100) NOT NULL,
    probability DOUBLE PRECISION NOT NULL,
    analyzed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_analysis_ci_run
        FOREIGN KEY (ci_run_id)
        REFERENCES ci_runs(id)
        ON DELETE CASCADE
);