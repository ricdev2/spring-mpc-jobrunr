package ric.sample.simple.mpcserver;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ric.sample.simple.mpcserver.tools.JobMcpTool;

import java.util.List;

@SpringBootApplication
public class MpcServerSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(MpcServerSpringApplication.class, args);
    }

    @Bean
    public List<ToolCallback> danTools(JobMcpTool jobMcpTool) {
        return List.of(ToolCallbacks.from(jobMcpTool));
    }
}
