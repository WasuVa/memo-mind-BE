package edu.icet.ecom.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = "edu.icet.ecom.repository")
public class MongoConfig {
    // MongoDB configuration is handled by Spring Boot auto-configuration
    // Connection details are defined in application.yml
}

