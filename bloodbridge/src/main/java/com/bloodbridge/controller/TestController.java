package com.bloodbridge.controller;

import com.bloodbridge.model.Donor;
import com.bloodbridge.model.Needy;
import com.bloodbridge.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "http://localhost:3000")
public class TestController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send-test-email")
    public String sendTestEmail(@RequestParam String donorEmail) {
        try {
            Needy needy = new Needy();
            needy.setName("Test Requester");
            needy.setEmail("test@example.com");
            needy.setPhone("123-456-7890");
            needy.setLocation("Test City");
            needy.setBloodGroup("O+");

            Donor donor = new Donor();
            donor.setName("Test Donor");
            donor.setEmail(donorEmail);
            donor.setBloodGroup("O+");
            donor.setLocation("Test City");
            emailService.sendBloodRequestNotification(needy, Arrays.asList(donor));
            
            return "Test email sent successfully to: " + donorEmail;
        } catch (Exception e) {
            return "Failed to send test email: " + e.getMessage();
        }
    }

    @PostMapping("/send-welcome-email")
    public String sendWelcomeEmail(@RequestParam String donorEmail) {
        try {
            Donor donor = new Donor();
            donor.setName("Test Donor");
            donor.setEmail(donorEmail);
            donor.setBloodGroup("O+");
            donor.setLocation("Test City");

            emailService.sendDonorWelcomeEmail(donor);
            
            return "Welcome email sent successfully to: " + donorEmail;
        } catch (Exception e) {
            return "Failed to send welcome email: " + e.getMessage();
        }
    }
}

