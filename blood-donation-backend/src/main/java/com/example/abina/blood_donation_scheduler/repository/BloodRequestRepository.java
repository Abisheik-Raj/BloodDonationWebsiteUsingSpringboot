package com.example.abina.blood_donation_scheduler.repository;

import com.example.abina.blood_donation_scheduler.model.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BloodRequestRepository extends JpaRepository<BloodRequest, Long> {
}
