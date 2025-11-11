package com.example.abina.blood_donation_scheduler.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.abina.blood_donation_scheduler.model.Availability;
import com.example.abina.blood_donation_scheduler.service.AvailabilityService;

import java.util.List;

@RestController
@RequestMapping("/api/availability")
@CrossOrigin(origins = "http://localhost:3000")
public class AvailabilityController {

    @Autowired
    private AvailabilityService availabilityService;

    @PostMapping
    public Availability createAvailability(@RequestBody Availability availability) {
        return availabilityService.createAvailability(availability);
    }

    @GetMapping
    public List<Availability> getAllAvailabilities() {
        return availabilityService.getAllAvailabilities();
    }

    @GetMapping("/{userId}")
    public List<Availability> getAvailabilityByUser(@PathVariable Long userId) {
        return availabilityService.getAvailabilityByUser(userId);
    }

    @PutMapping("/{id}/location")
    public Availability updateLocation(@PathVariable Long id, @RequestBody Availability availability) {
        return availabilityService.updateLocation(id, availability.getLocation());
    }

    @PutMapping("/{id}")
    public Availability updateAvailability(@PathVariable Long id, @RequestBody Availability availability) {
        return availabilityService.updateAvailability(id, availability);
    }
}
