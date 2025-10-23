package com.devjoliveira.integration.services;

import com.devjoliveira.integration.dto.EmailDTO;

/**
 * Pather Strategy Interface
 * with two implementations:
 * - MockEmailService
 * - SmtpEmailService
 * and call it in service with interface type
 * in profile based configuration we need to set
 * dev or test to use MockEmailService
 * and prod to use SmtpEmailService
 */
public interface EmailService {

	void sendPlainTextEmail(EmailDTO dto);
}
