package com.bloodbridge.controller;

import com.bloodbridge.model.Donor;
import com.bloodbridge.model.Needy;
import com.bloodbridge.service.NeedyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/api/needy")
@CrossOrigin(origins = "http://localhost:3000")
public class NeedyController {

    @Autowired
    private NeedyService needyService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Needy needy) {
        try {
            Needy savedNeedy = needyService.register(needy);
            return ResponseEntity.ok(savedNeedy);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Registration failed: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Needy needy) {
        return needyService.login(needy.getEmail(), needy.getPassword())
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(401).body("Invalid credentials"));
    }

    @PostMapping("/search-donors")
    public ResponseEntity<List<Donor>> searchDonorsWithNotification(@RequestBody SearchRequest request) {
        try {
            Needy needy = new Needy();
            needy.setName(request.getName());
            needy.setEmail(request.getEmail());
            needy.setPhone(request.getPhone());
            needy.setLocation(request.getLocation());
            needy.setBloodGroup(request.getBloodGroup());
            
            List<Donor> donors = needyService.searchDonorsAndNotify(
                request.getLocation(), 
                request.getBloodGroup(), 
                needy
            );
            return ResponseEntity.ok(donors);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    public static class SearchRequest {
        private String name;
        private String email;
        private String phone;
        private String location;
        private String bloodGroup;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }

        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }

        public String getBloodGroup() { return bloodGroup; }
        public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    }
}
