package com.example.loggingmonitoring;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LoggingMonitoringApplication {

    private static final Logger log =
            LoggerFactory.getLogger(LoggingMonitoringApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(LoggingMonitoringApplication.class, args);
    }

    @Bean
    CommandLineRunner applicationStartupLog() {
        return args -> log.info("Logging and Monitoring application started");
    }
}
