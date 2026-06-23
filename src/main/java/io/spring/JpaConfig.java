package io.spring;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "io.spring.infrastructure.jpa.repository")
@EntityScan(basePackages = "io.spring.infrastructure.jpa.entity")
public class JpaConfig {}
