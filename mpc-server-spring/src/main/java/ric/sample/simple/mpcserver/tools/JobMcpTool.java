package ric.sample.simple.mpcserver.tools;

import lombok.AllArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import ric.sample.simple.mpcserver.clients.JobRestClient;
import ric.sample.simple.mpcserver.dtos.JobInfo;
import ric.sample.simple.mpcserver.dtos.JobRequest;

@AllArgsConstructor
@Service
public class JobMcpTool {

    private JobRestClient jobRestClient;

    @Tool(name = "create_job", description = "This creates a job")
    public JobInfo createJob(String instructions) {
        return jobRestClient.createJob(new JobRequest(instructions));
    }

}
