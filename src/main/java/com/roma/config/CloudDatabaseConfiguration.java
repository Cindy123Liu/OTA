package com.roma.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.*;

import javax.sql.DataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;

/**
 * Cloud database configuration.
 * Note: Spring Cloud Connectors has been deprecated in Spring Boot 3.x.
 * Use Spring Boot's auto-configuration with cloud-specific properties instead.
 */
@Configuration
@Profile("cloud")
public class CloudDatabaseConfiguration {

    private final Logger log = LoggerFactory.getLogger(CloudDatabaseConfiguration.class);

    @Bean
    @ConfigurationProperties("spring.datasource.hikari")
    public DataSource dataSource() {
        log.info("Configuring JDBC datasource from cloud configuration");
        return DataSourceBuilder.create().build();
    }
}
