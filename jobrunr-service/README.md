# Job Service (Spring Boot + JobRunr)

This project is a sample Spring Boot application demonstrating background job scheduling using **JobRunr**. It uses MySQL as the storage backend for jobs and includes a dashboard for monitoring.

### Features
- **Job Scheduling**: Schedule tasks to run after a delay.
- **JobRunr Dashboard**: Web interface to monitor and manage jobs.
- **Docker Ready**: Dockerfile for container the app.

###  Requirements
- **Java 21**
- **Maven** (or use the provided `./mvnw`)
- **Docker**

### Stack
- **Language**: Java 21
- **Framework**: Spring Boot 4.0.3
- **Library**: JobRunr 8.3.1
- **Database**: MySQL 8.0
- **Package Manager**: Maven

### Configuration
The application is configured via `src/main/resources/application.properties`.

Key properties:
- `spring.datasource.url`: URL string for MySQL.
- `jobrunr.dashboard.enabled`: Set to `true` to enable the dashboard.
- `jobrunr.background-job-server.enabled`: Set to `true` to process jobs.

### Getting Started

#### Run the Application

Run an instance of MySQL (e.g., using Docker):
```bash
docker run --name mysql-jobs -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=jobs_scheduled -p 3307:3306 -d mysql:8.0
```
Enter the MySQL container to create the `jobrunr` schema:
```bashbash
docker exec -it mysql-jobs mysql -uroot -proot
```
Then run:
```sql
CREATE SCHEMA jobrunr;
```

Then create the user and grant permissions:
```sql
CREATE USER 'workerC'@'%' IDENTIFIED BY 'W0rK2$';
GRANT ALL PRIVILEGES ON jobrunr.* TO 'workerC'@'%';
FLUSH PRIVILEGES;
```

Then start the Spring Boot application:

Using Maven:
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="--spring.datasource.url=jdbc:mysql://localhost:3307/jobs_scheduled"
```

### 3. Access Dashboard
Once running, the JobRunr dashboard is available at:
[http://localhost:8000/dashboard](http://localhost:8000/dashboard) (or port 8080 depending on configuration).

### API Endpoints

#### Schedule a Job
- **Path**: `/jobs`
- **Method**: `POST`
- **Header**: `Content-Type: application/json`
- **Body**:
  ```json
  {
    "message": "Hello from JobRunr!"
  }
  ```
- **Response**: `202 Accepted` with Job ID.
- **Behavior**: Schedules a job to log the message after 2 minutes.

## Testing
Run unit tests using:
```bash
./mvnw test
```

## Project Structure
```text
.
├── src/main/java/ric/jobrun/example
│   ├── configs/       # Configuration (LocalConfig)
│   ├── controllers/   # REST Controllers (JobController)
│   ├── models/        # DTOs (JobRequest, JobInfo)
│   ├── services/      # Business Logic (JobService)
│   └── JobrunrApplication.java # Entry Point
├── src/main/resources
│   └── application.properties # App Config
├── Dockerfile         # Container definition
└── pom.xml            # Maven dependencies
```

## 📄 License
For integration details, see the main [README.md](../README.md)
