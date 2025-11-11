package com.example.abina.blood_donation_scheduler.service;

import com.example.abina.blood_donation_scheduler.model.Availability;
import com.example.abina.blood_donation_scheduler.repository.AvailabilityRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AvailabilityService {

    private final AvailabilityRepository availabilityRepository;

    public AvailabilityService(AvailabilityRepository availabilityRepository) {
        this.availabilityRepository = availabilityRepository;
    }

    public Availability createAvailability(Availability availability) {
        return availabilityRepository.save(availability);
    }

    public List<Availability> getAllAvailabilities() {
        return availabilityRepository.findAll();
    }

    public List<Availability> getAvailabilityByUser(Long userId) {
        return availabilityRepository.findByUserId(userId);
    }

    public Availability updateLocation(Long id, String newLocation) {
        Optional<Availability> optional = availabilityRepository.findById(id);
        if (optional.isPresent()) {
            Availability availability = optional.get();
            availability.setLocation(newLocation);
            return availabilityRepository.save(availability);
        }
        return null;
    }

    public Availability updateAvailability(Long id, Availability updated) {
        Optional<Availability> optional = availabilityRepository.findById(id);
        if (optional.isPresent()) {
            Availability availability = optional.get();
            availability.setLocation(updated.getLocation());
            availability.setDate(updated.getDate());
            availability.setTime(updated.getTime());
            availability.setUsername(updated.getUsername());
            return availabilityRepository.save(availability);
        }
        return null;
    }
}
