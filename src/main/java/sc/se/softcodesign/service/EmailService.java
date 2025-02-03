package sc.se.softcodesign.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${admin.email}")
    private String adminEmail;

    public void sendVisitorAlert(List<String> visitorDetails) {
        if (visitorDetails.isEmpty()) {
            return;
        }

        String subject = "ALERT: Visitors still active for over 8 hours!";
        String body = "The following visitors have not logged out for over 8 hours:\n\n" +
                String.join("\n", visitorDetails);

        sendEmail(adminEmail, subject, body);
    }

    public void sendWrongPinAlert(String employeeEmail) {
        String subject = "ALERT: Employee Entered Wrong PIN 3 Times!";
        String body = "Employee with email " + employeeEmail + " has entered the wrong PIN 3 times.";
        sendEmail(adminEmail, subject, body);
    }

    private void sendEmail(String to, String subject, String body) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(adminEmail);
            helper.setSubject(subject);
            helper.setText(body);

            mailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
