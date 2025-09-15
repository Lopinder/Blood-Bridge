package com.bloodbridge.repository;

import com.bloodbridge.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface DonorRepository extends JpaRepository<Donor, Long> {
    Optional<Donor> findByEmailAndPassword(String email, String password);
    
    // Search donors by location (case-insensitive)
    @Query("SELECT d FROM Donor d WHERE LOWER(d.location) LIKE LOWER(CONCAT('%', :location, '%'))")
    List<Donor> findByLocationContainingIgnoreCase(@Param("location") String location);
    
    // Search donors by location and blood group
    @Query("SELECT d FROM Donor d WHERE LOWER(d.location) LIKE LOWER(CONCAT('%', :location, '%')) AND d.bloodGroup = :bloodGroup")
    List<Donor> findByLocationContainingIgnoreCaseAndBloodGroup(@Param("location") String location, @Param("bloodGroup") String bloodGroup);
    
    // Find all donors in a specific location for email notifications
    @Query("SELECT d FROM Donor d WHERE LOWER(d.location) LIKE LOWER(CONCAT('%', :location, '%'))")
    List<Donor> findDonorsInLocation(@Param("location") String location);
}
