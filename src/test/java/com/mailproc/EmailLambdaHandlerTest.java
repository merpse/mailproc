package com.mailproc;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import com.amazonaws.services.lambda.runtime.Context;

import jakarta.mail.MessagingException;

public class EmailLambdaHandlerTest {
    private EmailLambdaHandler handler;
    private Context mockContext;

    @BeforeEach
    void setUp() {
        handler = new EmailLambdaHandler();
        mockContext = Mockito.mock(Context.class);
    }

    @Test
    void testHandleRequestSuccess() {
        Map<String, String> event = new HashMap<>();
        event.put("to", "to@test.com");
        event.put("subject", "Test Subject");
        event.put("body", "Test Body");
        try (MockedStatic<EmailSender> senderMock = Mockito.mockStatic(EmailSender.class)) {
            senderMock.when(() -> EmailSender.sendEmail(Mockito.anyString(), Mockito.anyString(), Mockito.anyString())).then(invocation -> null);
            String result = handler.handleRequest(event, mockContext);
            assertTrue(result.contains("Email sent successfully"));
        }
    }

    @Test
    void testHandleRequestMissingTo() {
        Map<String, String> event = new HashMap<>();
        event.put("subject", "Test Subject");
        event.put("body", "Test Body");
        String result = handler.handleRequest(event, mockContext);
        assertTrue(result.contains("Error: 'to' address is required."));
    }

    @Test
    void testHandleRequestFailure() {
        Map<String, String> event = new HashMap<>();
        event.put("to", "to@test.com");
        event.put("subject", "Test Subject");
        event.put("body", "Test Body");
        try (MockedStatic<EmailSender> senderMock = Mockito.mockStatic(EmailSender.class)) {
            senderMock.when(() -> EmailSender.sendEmail(Mockito.anyString(), Mockito.anyString(), Mockito.anyString())).thenThrow(new MessagingException("SMTP error"));
            String result = handler.handleRequest(event, mockContext);
            assertTrue(result.contains("Failed to send email: SMTP error"));
        }
    }
}
