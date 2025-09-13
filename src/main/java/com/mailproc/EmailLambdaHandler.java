package com.mailproc;

import java.util.Map;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

import jakarta.mail.MessagingException;

public class EmailLambdaHandler implements RequestHandler<Map<String, String>, String> {
    @Override
    public String handleRequest(Map<String, String> event, Context context) {
        String to = event.getOrDefault("to", "");
        String subject = event.getOrDefault("subject", "No Subject");
        String body = event.getOrDefault("body", "");
        if (to.isEmpty()) {
            return "Error: 'to' address is required.";
        }
        try {
            EmailSender.sendEmail(to, subject, body);
            return "Email sent successfully to " + to;
        } catch (MessagingException e) {
            return "Failed to send email: " + e.getMessage();
        }
    }
}
