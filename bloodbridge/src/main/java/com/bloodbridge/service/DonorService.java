package com.bloodbridge.service;

import com.bloodbridge.model.Donor;
import com.bloodbridge.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private EmailService emailService;

    public Donor register(Donor donor) {
        Donor savedDonor = donorRepository.save(donor);
        // Send welcome email to new donor
        emailService.sendDonorWelcomeEmail(savedDonor);
        return savedDonor;
    }

    public Optional<Donor> login(String email, String password) {
        return donorRepository.findByEmailAndPassword(email, password);
    }

    public List<Donor> searchDonors(String location, String bloodGroup) {
        if (bloodGroup != null && !bloodGroup.trim().isEmpty()) {
            return donorRepository.findByLocationContainingIgnoreCaseAndBloodGroup(location, bloodGroup);
        } else {
            return donorRepository.findByLocationContainingIgnoreCase(location);
        }
    }

    public List<Donor> getDonorsInLocation(String location) {
        return donorRepository.findDonorsInLocation(location);
    }
}
