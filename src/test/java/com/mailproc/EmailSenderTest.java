package com.mailproc;

import jakarta.mail.MessagingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class EmailSenderTest {
    @BeforeEach
    void setUp() {
        // Set environment variables for test
        System.setProperty("SMTP_HOST", "smtp.test.com");
        System.setProperty("SMTP_PORT", "587");
        System.setProperty("SMTP_USER", "testuser");
        System.setProperty("SMTP_PASS", "testpass");
        System.setProperty("SMTP_FROM", "test@test.com");
    }

    @Test
    void testSendEmailSuccess() {
        try (MockedStatic<jakarta.mail.Transport> transportMock = Mockito.mockStatic(jakarta.mail.Transport.class)) {
            transportMock.when(() -> jakarta.mail.Transport.send(Mockito.any())).then(invocation -> null);
            assertDoesNotThrow(() -> EmailSender.sendEmail("to@test.com", "Test Subject", "Test Body"));
        }
    }

    @Test
    void testSendEmailFailure() {
        try (MockedStatic<jakarta.mail.Transport> transportMock = Mockito.mockStatic(jakarta.mail.Transport.class)) {
            transportMock.when(() -> jakarta.mail.Transport.send(Mockito.any())).thenThrow(new MessagingException("SMTP error"));
            MessagingException ex = assertThrows(MessagingException.class, () -> EmailSender.sendEmail("to@test.com", "Test Subject", "Test Body"));
            assertEquals("SMTP error", ex.getMessage());
        }
    }
}
