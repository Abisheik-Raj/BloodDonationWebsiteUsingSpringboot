package com.example.abina.blood_donation_scheduler.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.abina.blood_donation_scheduler.model.Availability;

import java.util.List;

public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
    List<Availability> findByUserId(Long userId);
}
