package com.bloodbridge.service;

import com.bloodbridge.model.Donor;
import com.bloodbridge.model.Needy;
import com.bloodbridge.repository.NeedyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NeedyService {

    @Autowired
    private NeedyRepository needyRepository;

    @Autowired
    private DonorService donorService;

    @Autowired
    private EmailService emailService;

    public Needy register(Needy needy) {
        return needyRepository.save(needy);
    }

    public Optional<Needy> login(String email, String password) {
        return needyRepository.findByEmailAndPassword(email, password);
    }

    public List<Donor> searchDonorsAndNotify(String location, String bloodGroup, Needy needy) {
        // Search for donors
        List<Donor> donors = donorService.searchDonors(location, bloodGroup);
        
        // Send email notifications to all donors in the same location
        if (!donors.isEmpty()) {
            emailService.sendBloodRequestNotification(needy, donors);
        }
        
        return donors;
    }
}
