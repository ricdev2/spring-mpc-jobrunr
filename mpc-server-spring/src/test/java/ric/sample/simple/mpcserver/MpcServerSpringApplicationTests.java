package ric.sample.simple.mpcserver;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import ric.sample.simple.mpcserver.clients.JobRestClient;
import ric.sample.simple.mpcserver.dtos.JobInfo;
import ric.sample.simple.mpcserver.dtos.JobRequest;
import ric.sample.simple.mpcserver.tools.JobMcpTool;

@SpringBootTest
class MpcServerSpringApplicationTests {

    @Test
    void contextLoads() {
        JobRestClient jobRestClient = Mockito.mock(JobRestClient.class);
        Mockito.when(jobRestClient.createJob(Mockito.any(JobRequest.class))).thenReturn(new JobInfo("1233"));
        JobMcpTool jobMcpTool = new JobMcpTool(jobRestClient);
        JobInfo job = jobMcpTool.createJob(Mockito.anyString());

        Assertions.assertNotNull(job);
        Assertions.assertTrue(StringUtils.isNotBlank(job.idJob()), "ID not generated");
    }

}
