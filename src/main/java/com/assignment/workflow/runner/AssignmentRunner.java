package com.assignment.workflow.runner;

import com.assignment.workflow.config.AssignmentProperties;
import com.assignment.workflow.exception.WorkflowException;
import com.assignment.workflow.model.FinalQuerySubmissionRequest;
import com.assignment.workflow.model.GenerateWebhookRequest;
import com.assignment.workflow.model.GenerateWebhookResponse;
import com.assignment.workflow.service.SubmissionService;
import com.assignment.workflow.service.WebhookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AssignmentRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(AssignmentRunner.class);

    private final AssignmentProperties properties;
    private final WebhookService webhookService;
    private final SubmissionService submissionService;

    public AssignmentRunner(AssignmentProperties properties,
            WebhookService webhookService,
            SubmissionService submissionService) {
        this.properties = properties;
        this.webhookService = webhookService;
        this.submissionService = submissionService;
    }

    @Override
    public void run(ApplicationArguments args) {
        log.info("Starting HealthRx SQL automation workflow...");

        GenerateWebhookRequest webhookRequest = new GenerateWebhookRequest(
                properties.getUser().getName(),
                properties.getUser().getRegNo(),
                properties.getUser().getEmail());

        GenerateWebhookResponse webhookResponse = webhookService.generateWebhook(webhookRequest);
        log.info("Received webhook endpoint: {}", webhookResponse.getWebhook());

        int lastTwoDigits = extractLastTwoDigits(properties.getUser().getRegNo());
        boolean isOddQuestion = lastTwoDigits % 2 != 0;
        log.info("Registration number last two digits: {} => SQL Question PDF: {}",
                lastTwoDigits,
                isOddQuestion ? "Question 1" : "Question 2");

        FinalQuerySubmissionRequest submissionRequest = new FinalQuerySubmissionRequest(properties.getFinalQuery());
        submissionService.submitFinalQuery(webhookResponse.getAccessToken(), submissionRequest);

        log.info("Workflow completed successfully. Monitor the provided webhook URL for evaluation results.");
    }

    private int extractLastTwoDigits(String regNo) {
        String digitsOnly = regNo.replaceAll("[^0-9]", "");
        if (digitsOnly.isEmpty()) {
            throw new WorkflowException("Registration number does not contain any digits: " + regNo);
        }
        String relevantDigits = digitsOnly.length() >= 2
                ? digitsOnly.substring(digitsOnly.length() - 2)
                : digitsOnly;
        return Integer.parseInt(relevantDigits);
    }
}
