package com.devjoliveira.integration.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.devjoliveira.integration.services.EmailService;
import com.devjoliveira.integration.services.SendGridEmailService;

@Configuration
@Profile("dev")
public class DevConfig {

	@Bean
	EmailService emailService() {
		return new SendGridEmailService();
	}
}
