package com.example.abina.blood_donation_scheduler.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.abina.blood_donation_scheduler.repository.DonationCycleRepository;
import com.example.abina.blood_donation_scheduler.repository.BloodRequestRepository;
import com.example.abina.blood_donation_scheduler.repository.EventRepository;
import com.example.abina.blood_donation_scheduler.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:3000")
public class DashboardController {

    private final DonationCycleRepository donationRepo;
    private final EventRepository eventRepo; // for upcoming drives
    private final BloodRequestRepository urgentRepo; // for urgent requests
    private final UserRepository userRepo;

    public DashboardController(DonationCycleRepository donationRepo,
            EventRepository eventRepo,
            BloodRequestRepository urgentRepo,
            UserRepository userRepo) {
        this.donationRepo = donationRepo;
        this.eventRepo = eventRepo;
        this.urgentRepo = urgentRepo;
        this.userRepo = userRepo;
    }

    @GetMapping("/stats")
    public Map<String, Object> getStats(@RequestParam String email) {
        Map<String, Object> stats = new HashMap<>();

        // Find userId from email
        Long userId = userRepo.findByEmail(email)
                .map(u -> u.getId())
                .orElse(null);

        long totalDonations = 0;
        if (userId != null)
            totalDonations = donationRepo.countByUserId(userId);

        long upcomingDrives = eventRepo.count(); // change to filtered upcoming ones if needed
        long urgentRequests = urgentRepo.count();

        stats.put("totalDonations", totalDonations);
        stats.put("upcomingDrives", upcomingDrives);
        stats.put("urgentRequests", urgentRequests);

        return stats;
    }
}
