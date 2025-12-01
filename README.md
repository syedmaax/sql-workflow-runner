# SQL Workflow Runner

Spring Boot command-line application that automates the HealthRx SQL assignment workflow:

1. Generates the webhook + JWT token using the hiring API.
2. Determines which SQL question applies based on the registration number.
3. Submits the final SQL query to the provided webhook automatically.

## Prerequisites

- Java 17 or later
- Maven 3.9+
- Internet access to reach the HealthRx APIs

## Configuration

Edit `src/main/resources/application.properties` and set:

- `assignment.user.reg-no` – your registration number
- `assignment.user.email` – your email ID
- `assignment.final-query` – the SQL query taken from the correct PDF

The URLs already point to the hiring APIs. The name defaults to **Avijit Pratap Singh**, update it if needed.

> **Note:** Replace the placeholder line that starts with `-- TODO` with the actual SQL statement so it can be submitted.

## Build & Run

```powershell
# From the project root
mvn clean package
java -jar target/sql-workflow-runner-0.0.1-SNAPSHOT.jar
```

The application runs as a CLI process. On startup it executes the full workflow and logs progress:

- Webhook generation status
- Which SQL question applies (Question 1 for odd, Question 2 for even last two digits)
- Submission confirmation

Any failures throw a descriptive error and exit with a non-zero status so CI/CD pipelines can detect issues.

## Project Structure

```
pom.xml
src
 └── main
     ├── java
     │   └── com.assignment.workflow
     │       ├── SqlWorkflowRunnerApplication.java
     │       ├── config
     │       │   └── AssignmentProperties.java
     │       ├── exception
     │       │   └── WorkflowException.java
     │       ├── model
     │       │   ├── FinalQuerySubmissionRequest.java
     │       │   ├── GenerateWebhookRequest.java
     │       │   └── GenerateWebhookResponse.java
     │       ├── runner
     │       │   └── AssignmentRunner.java
     │       └── service
     │           ├── SubmissionService.java
     │           └── WebhookService.java
     └── resources
         └── application.properties
```

## Logging

Default log level is `INFO`. Adjust `logging.level.com.assignment.workflow` in `application.properties` for more/less verbosity.

## Packaging

The Maven build produces `sql-workflow-runner-0.0.1-SNAPSHOT.jar` which contains the Spring Boot fat JAR and is ready for deployment on any machine with Java 17+.
