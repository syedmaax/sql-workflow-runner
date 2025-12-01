package com.assignment.workflow.service;

import com.assignment.workflow.config.AssignmentProperties;
import com.assignment.workflow.exception.WorkflowException;
import com.assignment.workflow.model.GenerateWebhookRequest;
import com.assignment.workflow.model.GenerateWebhookResponse;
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
public class WebhookService {

    private static final Logger log = LoggerFactory.getLogger(WebhookService.class);

    private final RestTemplate restTemplate;
    private final AssignmentProperties properties;

    public WebhookService(RestTemplate restTemplate, AssignmentProperties properties) {
        this.restTemplate = restTemplate;
        this.properties = properties;
    }

    public GenerateWebhookResponse generateWebhook(GenerateWebhookRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<GenerateWebhookRequest> entity = new HttpEntity<>(request, headers);

        try {
            ResponseEntity<GenerateWebhookResponse> response = restTemplate.exchange(
                    properties.getGenerateWebhookUrl(),
                    HttpMethod.POST,
                    entity,
                    GenerateWebhookResponse.class);

            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new WorkflowException("Failed to generate webhook. HTTP Status: " + response.getStatusCode());
            }

            GenerateWebhookResponse body = response.getBody();
            if (body == null) {
                throw new WorkflowException("Webhook response body is empty");
            }

            if (body.getWebhook() == null || body.getAccessToken() == null) {
                throw new WorkflowException("Webhook response is missing required fields");
            }

            log.info("Successfully generated webhook endpoint.");
            return body;
        } catch (RestClientException ex) {
            throw new WorkflowException("Error while calling generateWebhook API", ex);
        }
    }
}
