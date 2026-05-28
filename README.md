# Integration of Spring MPC and JobRunr for Job Scheduling

This repository contains a simple example of using Spring MPC (Model Context Protocol) with JobRunr to create a job scheduling.

## Project Overview

### **JobRunr Service** - Background Job Scheduler

A robust job scheduling service built with JobRunr that handles:
- Scheduling background tasks to execute at specified times
- Persisting job state in H2
- Providing a web dashboard for job monitoring
- Exposing REST APIs for job creation

### **MPC Server Spring** - AI-Powered Job Manager
A Spring Model Context Protocol (MCP) server that:
- Exposes job management capabilities as AI tools
- Allows AI assistants to create and manage jobs
- Acts as a bridge between AI clients and the JobRunr service
- Demonstrates the integration of AI capabilities with traditional background job processing

### Prerequisites

- Java 21
- Cursor GUI
- Maven 3.6+

## Architecture

![Diagram of solution](imgs/medium_post_jobrunr-2.png)

* User inputs job instructions to Cursor
* Cursor sends tool invocation to MPC Server
* MPC Server calls JobRunr Service to schedule the job
* JobRunr Service persists job in H2 and executes it at the scheduled time
* JobRunr Service provides a dashboard for monitoring job status

#### Build and Run JobRunr Service

```bash
cd jobrunr-service

# Build the project
./mvnw clean install

# Run the service
./mvnw spring-boot:run
```

Access the JobRunr dashboard at: `http://localhost:8090/dashboard`

#### Build MPC Server (in another terminal)

```bash
cd mpc-server-spring

# Build the project
./mvnw clean install
```

## How to test it?

The MPC Server communicates with the JobRunr Service via HTTP REST calls:

1. **User/AI System** → Sends tool invocation to MPC Server
2. **MPC Server** → Calls `JobRestClient` to HTTP POST request to JobRunr Service
3. **JobRunr Service** → Receives job request, schedules job, returns job ID
4. **JobRunr Service** → Persists job in H2 database
5. **MPC Server** → Returns job info to AI System

### API Contract

#### JobRunr Service - Schedule Job Endpoint

- **URL**: `http://localhost:8090/jobs`
- **Method**: `POST`
- **Content-Type**: `application/json`
- **Request Body**:
  ```json
  {
    "instructions": "Your job instruction here"
  }
  ```
- **Response** (202 Accepted):
  ```json
  {
    "idJob": "uuid-of-the-job"
  }
  ```

#### MPC Server - Available Tools

- **Tool Name**: `create_job`
- **Tool Description**: "This creates a job"
- **Parameters**:
  - `instructions` (String) - The job instructions
- **Returns**: Job information with job ID


## Testing

### Run Tests for JobRunr Service

```bash
cd jobrunr-service
mvn test
```

### Run Tests for MPC Server

```bash
cd mpc-server-spring
mvn test
```

## 🔗 Related Resources

- [JobRunr Documentation](https://www.jobrunr.io/)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring AI Documentation](https://spring.io/projects/spring-ai)
- [Model Context Protocol Specification](https://modelcontextprotocol.io)
- [MySQL Documentation](https://dev.mysql.com/doc/)

---
