package com.assignment.workflow.config;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "assignment")
public class AssignmentProperties {

    @NotBlank
    private String generateWebhookUrl;

    @NotBlank
    private String submitWebhookUrl;

    @NotNull
    private User user;

    @NotBlank
    private String finalQuery;

    public String getGenerateWebhookUrl() {
        return generateWebhookUrl;
    }

    public void setGenerateWebhookUrl(String generateWebhookUrl) {
        this.generateWebhookUrl = generateWebhookUrl;
    }

    public String getSubmitWebhookUrl() {
        return submitWebhookUrl;
    }

    public void setSubmitWebhookUrl(String submitWebhookUrl) {
        this.submitWebhookUrl = submitWebhookUrl;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getFinalQuery() {
        return finalQuery;
    }

    public void setFinalQuery(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    public static class User {

        @NotBlank
        private String name;

        @NotBlank
        private String regNo;

        @Email
        @NotBlank
        private String email;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getRegNo() {
            return regNo;
        }

        public void setRegNo(String regNo) {
            this.regNo = regNo;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }
}
