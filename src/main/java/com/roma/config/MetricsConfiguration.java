package com.roma.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;

/**
 * Metrics configuration using Micrometer (Spring Boot 3.x default).
 * Dropwizard metrics have been replaced with Micrometer which is auto-configured by Spring Boot.
 */
@Configuration
public class MetricsConfiguration {

    private final Logger log = LoggerFactory.getLogger(MetricsConfiguration.class);

    @PostConstruct
    public void init() {
        log.debug("Metrics configuration initialized - using Micrometer (Spring Boot default)");
    }
}
