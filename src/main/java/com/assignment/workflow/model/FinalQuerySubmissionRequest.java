package com.assignment.workflow.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public class FinalQuerySubmissionRequest {

    @NotBlank
    private String finalQuery;

    public FinalQuerySubmissionRequest() {
    }

    public FinalQuerySubmissionRequest(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    @JsonProperty("finalQuery")
    public String getFinalQuery() {
        return finalQuery;
    }

    public void setFinalQuery(String finalQuery) {
        this.finalQuery = finalQuery;
    }
}
