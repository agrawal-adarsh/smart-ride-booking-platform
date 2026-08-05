package com.smartride.user.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Optional;

import com.smartride.common.constants.CommonConstants;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class JpaAuditConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {

        // Authentication aane ke baad
        // SecurityContextHolder se username return karenge.

        return () -> Optional.of(CommonConstants.SYSTEM);
    }
}