package com.example.abina.blood_donation_scheduler.repository;

import com.example.abina.blood_donation_scheduler.model.DonationCycle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DonationCycleRepository extends JpaRepository<DonationCycle, Long> {
    Long countByContactEmail(String contactEmail);

    List<DonationCycle> findByUserId(Long userId);

    List<DonationCycle> findByContactEmail(String contactEmail);

    long countByUserId(Long userId);
}
