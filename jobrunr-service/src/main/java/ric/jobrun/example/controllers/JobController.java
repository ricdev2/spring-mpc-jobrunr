package ric.jobrun.example.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ric.jobrun.example.models.JobInfo;
import ric.jobrun.example.models.JobRequest;
import ric.jobrun.example.services.JobService;

@RestController
@RequestMapping("/jobs")
@AllArgsConstructor
public class JobController {

    private JobService jobService;

    @PostMapping
    public ResponseEntity<JobInfo> request(@RequestBody JobRequest request) {
        String id = jobService.toSchedule(request.message());
        return ResponseEntity.accepted().body(new JobInfo(id));
    }
}
