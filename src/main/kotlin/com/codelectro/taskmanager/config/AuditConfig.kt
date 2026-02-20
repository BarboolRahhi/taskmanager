package com.codelectro.taskmanager.config

import com.codelectro.taskmanager.service.AuthService
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.domain.AuditorAware
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import java.util.Optional

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
class AuditConfig(
    private val authService: AuthService
) {

    @Bean
    fun auditorProvider(): AuditorAware<String> {
        return AuditorAware {
            try {
                val user = authService.getCurrentLoggedUser()
                Optional.of(user)
            } catch (e: Exception) {
                Optional.empty()
            }
        }
    }
}
