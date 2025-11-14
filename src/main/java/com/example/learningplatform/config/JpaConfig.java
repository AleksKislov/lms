package com.example.learningplatform.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.example.learningplatform.repository")
@EnableTransactionManagement
public class JpaConfig {
    // Additional JPA configuration if needed
}