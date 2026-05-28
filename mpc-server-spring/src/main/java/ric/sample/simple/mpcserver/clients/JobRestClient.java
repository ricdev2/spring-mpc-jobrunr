package ric.sample.simple.mpcserver.clients;

import org.springframework.stereotype.Service;
import ric.sample.simple.mpcserver.dtos.JobInfo;
import ric.sample.simple.mpcserver.dtos.JobRequest;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class JobRestClient {

    public static final String JOB_SERVICE_URL = "http://localhost:8090/jobs";

    public JobInfo createJob(JobRequest jobRequest) {
        ObjectMapper objectMapper = new ObjectMapper();
        String body = objectMapper.writeValueAsString(jobRequest);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(JOB_SERVICE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return objectMapper.readValue(response.body(), JobInfo.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
