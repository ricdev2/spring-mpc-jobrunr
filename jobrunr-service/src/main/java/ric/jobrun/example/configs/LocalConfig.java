package ric.jobrun.example.configs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LocalConfig {

    // Required for Jobrunr deserialization method.
    @Bean
    public Logger logger() {
        return LoggerFactory.getLogger("JobService");
    }


}
