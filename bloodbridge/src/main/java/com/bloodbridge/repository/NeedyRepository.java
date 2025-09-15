package com.bloodbridge.repository;

import com.bloodbridge.model.Needy;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface NeedyRepository extends JpaRepository<Needy, Long> {
    Optional<Needy> findByEmailAndPassword(String email, String password);
}
