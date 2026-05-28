# MPC Server Spring

A Spring Boot application implementing a Model Context Protocol (MCP) server using Spring AI. This server provides AI tools for job management, allowing AI assistants to interact with job scheduling systems.

## Features

- **MCP Server**: Implements the Model Context Protocol for AI tool integration
- **Job Creation Tool**: Provides a `create_job` tool that allows AI assistants to create jobs by sending instructions to a job service
- **REST Client Integration**: Uses a REST client to communicate with external job services

## Prerequisites

- Java 21 or higher
- Maven 3.6+

## Dependencies

- Spring Boot 4.0.5
- Spring MCP Server 2.0.0-M4
- Lombok

## Installation

Clone the repository:
   ```bash
   git clone <repository-url>
   cd mpc-server-spring
   ```
Build the project:
   ```bash
   ./mvnw clean install
   ```

## Usage

### Starting the MCP Server

Ensure the MCP server is enabled in `application.yaml`:
```yaml
   spring:
        ai:
         mcp:
           server:
             name: demo-mcp-server
             version: 1.0.0
           client:
           connections:
             my-local-server:
               transport: sse
               url: http://localhost:8080/mcp/sse
```

The MCP server will start and listen for connections from MCP clients.

### Using the MCP Server

This MCP server provides tools that can be invoked by compatible MCP clients, such as AI assistants or development tools that support the Model Context Protocol.

#### Connecting to the Server

MCP servers typically communicate via standard input/output (stdio) or HTTP. For Spring AI MCP servers, the connection method depends on the client implementation.

#### Available Tools

- **create_job**: Creates a new job with the provided instructions
  - Input: `instructions` (String) - The job instructions
  - Output: `JobInfo` containing the job ID

Example tool invocation (as seen by an MCP client):
```
Tool: create_job
Parameters: {"instructions": "Process data file xyz"}
Response: {"idJob": "job-12345"}
```

#### Integration with JobRunr

The server is designed to work with JobRunr or similar job scheduling systems. The `create_job` tool sends a POST request to `http://localhost:8080/jobs` with the job instructions. Ensure that a job service is running on that endpoint to handle job creation.

### Example Workflow

1. Start the MCP server as described above
2. Connect an MCP-compatible client (e.g., an AI assistant with MCP support)
3. The client can discover available tools automatically
4. Invoke the `create_job` tool with job instructions
5. The server processes the request and returns job information

## Configuration

The application is configured via `src/main/resources/application.yaml`:

```yaml
spring:
  main:
    web-application-type: none
  ai:
    mcp:
      server:
        name: demo-mcp-server
        version: 1.0.0
```

Note: The `web-application-type` is set to `none`, making this a non-web application focused solely on MCP server functionality.

## Testing

Run the tests:
```bash
./mvnw test
```

### Promting the MCP Server

create a create_job with instructions hello concat the current date

