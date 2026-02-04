package com.smart.service;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.stereotype.Service;

import java.util.Properties;

@Service
public class EmailService {

    public boolean sendEmail(String subject, String message, String to) {

        boolean f = false;

        String from = "gbgmi1482@gmail.com";

        // SMTP properties
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

        // Session
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(
                        "gbgmi1482@gmail.com",
                        "pipj lahf fmpi owlw" // Gmail App Password
                );
            }
        });

        session.setDebug(true);

        try {
            MimeMessage m = new MimeMessage(session);

            m.setFrom(new InternetAddress(from));
            m.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            m.setSubject(subject);
       //     m.setText(message);
            m.setContent(message, "text/html");

            Transport.send(m);

            System.out.println("Email sent successfully");
            f = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return f;
    }
}
