package com.assignment.workflow.service;

import com.assignment.workflow.config.AssignmentProperties;
import com.assignment.workflow.exception.WorkflowException;
import com.assignment.workflow.model.FinalQuerySubmissionRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class SubmissionService {

    private static final Logger log = LoggerFactory.getLogger(SubmissionService.class);

    private final RestTemplate restTemplate;
    private final AssignmentProperties properties;

    public SubmissionService(RestTemplate restTemplate, AssignmentProperties properties) {
        this.restTemplate = restTemplate;
        this.properties = properties;
    }

    public void submitFinalQuery(String accessToken, FinalQuerySubmissionRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set(HttpHeaders.AUTHORIZATION, accessToken);
        HttpEntity<FinalQuerySubmissionRequest> entity = new HttpEntity<>(request, headers);

        try {
            ResponseEntity<Void> response = restTemplate.exchange(
                    properties.getSubmitWebhookUrl(),
                    HttpMethod.POST,
                    entity,
                    Void.class);

            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new WorkflowException(
                        "Failed to submit final SQL query. HTTP Status: " + response.getStatusCode());
            }

            log.info("Successfully submitted final SQL query to test webhook.");
        } catch (RestClientException ex) {
            throw new WorkflowException("Error while submitting final SQL query", ex);
        }
    }
}
