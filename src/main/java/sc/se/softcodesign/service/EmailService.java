package sc.se.softcodesign.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${admin.email}")
    private String adminEmail;

    @Value("${spring.mail.username}")
    private String senderEmail;

    @Value("${app.organization.domain}")
    private String organizationDomain;

    public void sendVisitorAlert(List<String> visitorDetails) {
        if (visitorDetails.isEmpty()) {
            return;
        }

        String subject = "ALERT: Visitors still active for over 8 hours!";
        String body = "The following visitors have not logged out for over 8 hours:\n\n" +
                String.join("\n", visitorDetails);

        sendEmail(adminEmail, subject, body);
    }

    public void sendEmployeePin(String to, String firstName, String employeePin) {
        String subject = "Your Employee PIN Code";
        String body = "Dear " + firstName + ",\n\n"
                + "Your employee PIN code is: " + employeePin + "\n\n"
                + "Please use this PIN for authentication.\n\n"
                + "Best Regards,\nSoftcode Sign";
        sendEmail(to, subject, body);
    }

    public void sendEmployeeSuccessfulLogut(String to, String firstName) {
        String subject = "Logout Confirmation";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = LocalDateTime.now().format(formatter);
        String body = "Dear " + firstName + ",\n\n"
                + "You have successfully logged out at " + formattedDateTime + ".\n\n"
                + "If this wasn't you, please contact the admin immediately.\n\n"
                + "Best Regards,\nSoftcode Sign";
        sendEmail(to, subject, body);
    }

    public void sendFailedAttemptAlert(String message) {
        String subject = "ALERT: Multiple Failed PIN Attempts";
        String body = "An employee has entered the wrong PIN 3 times or more. \n\nDetails: " + message;
        sendEmail(adminEmail, subject, body);
    }

    public void sendVisitorRegistrationNotification(String hostEmail, String visitorFirstName, String visitorLastName) {
        String subject = "New Visitor Registration";
        String body = "Dear Host,\n\n"
                + "A new visitor has registered:\n"
                + "Name: " + visitorFirstName + " " + visitorLastName + "\n\n"
                + "Please prepare to welcome your visitor.\n\n"
                + "Best Regards,\nSoftcode Sign";

        sendEmail(hostEmail, subject, body);
    }

    private void sendEmail(String to, String subject, String body) {
        // Do not allow sending emails to outside organization until confirmed
        // and the endpoints are properly secured
        if(!to.endsWith(organizationDomain)) {
            throw new IllegalArgumentException("Email can't be sent to external domains: " + to + " is not part of " + organizationDomain);
        }

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setFrom(senderEmail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body);

            mailSender.send(message);
        } catch (MessagingException e) {
            log.error("Failed to send email: " + e.getMessage());
        }
    }
}
