package com.example.abina.blood_donation_scheduler.service;

import com.example.abina.blood_donation_scheduler.model.DonationCycle;
import com.example.abina.blood_donation_scheduler.repository.DonationCycleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonationCycleService {

    private final DonationCycleRepository donationCycleRepository;

    public DonationCycleService(DonationCycleRepository donationCycleRepository) {
        this.donationCycleRepository = donationCycleRepository;
    }

    public DonationCycle createDonation(DonationCycle donation) {
        int daysGap = donation.getDonationType().equalsIgnoreCase("Whole Blood") ? 90 : 30;
        donation.setNextEligibleDate(donation.getLastDonationDate().plusDays(daysGap));
        return donationCycleRepository.save(donation);
    }

    public List<DonationCycle> getAllDonations() {
        return donationCycleRepository.findAll();
    }

    public List<DonationCycle> getDonationsByUser(Long userId) {
        return donationCycleRepository.findByUserId(userId);
    }

    // ✅ new method
    public List<DonationCycle> getDonationsByEmail(String email) {
        return donationCycleRepository.findByContactEmail(email);
    }
}
