package ric.jobrun.example.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jobrunr.jobs.JobId;
import org.jobrunr.scheduling.JobScheduler;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class JobService {

    private final JobScheduler jobScheduler;

    public String toSchedule(String message) {
        JobId job = jobScheduler
                .schedule(Instant.now().plus(2, ChronoUnit.MINUTES),
                        () -> log.info("Message: {}", message));
        return job.asUUID().toString();
    }

}
