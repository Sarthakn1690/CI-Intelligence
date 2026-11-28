package com.ciintelligence.backend.service;

import com.ciintelligence.backend.entity.CIRun;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class MLClient {

    private final RestClient restClient;

    public MLClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://127.0.0.1:8001")
                .build();
    }

    public Object predict(CIRun run) {

        Map<String, Object> request = Map.of(
            "logs_text",
            run.getLogsText() == null ? "" : run.getLogsText(),

            "diff_text",
            run.getDiffText() == null ? "" : run.getDiffText(),

            "changed_files_text",
            run.getChangedFilesText() == null ? "" : run.getChangedFilesText(),

            "workflow_text",
            run.getWorkflowName() == null ? "" : run.getWorkflowName(),

            "language", "python",
            "total_jobs", 1,
            "total_steps", 1,
            "total_failed_jobs",
            "FAILURE".equals(run.getStatus()) ? 1 : 0,
            "total_failed_steps",
            "FAILURE".equals(run.getStatus()) ? 1 : 0
        );

        System.out.println("CALLING ML SERVICE: http://127.0.0.1:8001/predict");

        return restClient.post()
                .uri("/predict")
                .body(request)
                .retrieve()
                .body(Object.class);
    }
}