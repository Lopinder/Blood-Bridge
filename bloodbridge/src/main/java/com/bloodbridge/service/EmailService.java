package com.bloodbridge.service;

import com.bloodbridge.model.Donor;
import com.bloodbridge.model.Needy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import java.util.List;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username:}")
    private String mailFrom;

    public void sendBloodRequestNotification(Needy needy, List<Donor> donors) {
        int sentCount = 0;
        for (Donor donor : donors) {
            try {
                MimeMessage mimeMessage = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

                helper.setTo(donor.getEmail());
                helper.setFrom(mailFrom);
                helper.setSubject("Urgent Blood Donation Request - BloodBridge");
                helper.setText(buildBloodRequestEmail(needy, donor), true);

                mailSender.send(mimeMessage);
                sentCount++;
                System.out.println("Email sent successfully to: " + donor.getEmail());
            } catch (Exception e) {
                System.err.println("Failed to send email to " + donor.getEmail() + ": " + e.getMessage());
            }
        }
        if (sentCount == 0) {
            throw new IllegalStateException("No emails were sent. Check SMTP credentials and network access.");
        }
    }

    private String buildBloodRequestEmail(Needy needy, Donor donor) {
        return String.format("""
            <html>
            <body style="font-family: Arial, sans-serif; color: #333;">
                <h2 style="color: red;">🩸 URGENT BLOOD DONATION REQUEST 🩸</h2>
                <p>Dear <b>%s</b>,</p>
                <p>Someone in your area urgently needs blood donation. Your blood group <b>%s</b> is compatible.</p>
                
                <h3>Request Details:</h3>
                <ul>
                    <li><b>Requester:</b> %s</li>
                    <li><b>Blood Group Needed:</b> %s</li>
                    <li><b>Location:</b> %s</li>
                    <li><b>Contact Email:</b> %s</li>
                    <li><b>Contact Phone:</b> %s</li>
                </ul>

                <p>Please contact the requester directly if you are available to help.</p>
                
                <p style="color: green; font-weight: bold;">Thank you for being a lifesaver!</p>
                <p>Best regards,<br>BloodBridge Team</p>
                <hr>
                <small>This is an automated notification. Do not reply to this email.</small>
            </body>
            </html>
            """,
            donor.getName(),
            donor.getBloodGroup(),
            needy.getName(),
            needy.getBloodGroup(),
            needy.getLocation(),
            needy.getEmail(),
            needy.getPhone()
        );
    }

    public void sendDonorWelcomeEmail(Donor donor) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            helper.setTo(donor.getEmail());
            helper.setFrom(mailFrom);
            helper.setSubject("Welcome to BloodBridge - Thank You for Joining!");
            helper.setText(buildWelcomeEmail(donor), true);

            mailSender.send(mimeMessage);
            System.out.println("Welcome email sent to: " + donor.getEmail());
        } catch (Exception e) {
            System.err.println("Failed to send welcome email to " + donor.getEmail() + ": " + e.getMessage());
        }
    }

    private String buildWelcomeEmail(Donor donor) {
        return String.format("""
            <html>
            <body style="font-family: Arial, sans-serif; color: #333;">
                <h2 style="color: darkred;">Welcome to BloodBridge, %s! 🩸</h2>
                <p>Thank you for registering as a blood donor. Your decision to help save lives is truly commendable.</p>
                
                <h3>Your Profile:</h3>
                <ul>
                    <li><b>Name:</b> %s</li>
                    <li><b>Blood Group:</b> %s</li>
                    <li><b>Location:</b> %s</li>
                    <li><b>Email:</b> %s</li>
                </ul>

                <p>You will receive notifications whenever someone in your area needs blood.</p>
                
                <p style="color: green; font-weight: bold;">Each donation can save up to 3 lives!</p>
                <p>Best regards,<br>BloodBridge Team</p>
            </body>
            </html>
            """,
            donor.getName(),
            donor.getName(),
            donor.getBloodGroup(),
            donor.getLocation(),
            donor.getEmail()
        );
    }
}
