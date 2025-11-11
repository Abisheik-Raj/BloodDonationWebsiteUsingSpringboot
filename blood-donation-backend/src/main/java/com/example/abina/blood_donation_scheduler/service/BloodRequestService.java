package com.example.abina.blood_donation_scheduler.service;

import com.example.abina.blood_donation_scheduler.model.BloodRequest;
import com.example.abina.blood_donation_scheduler.repository.BloodRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BloodRequestService {

    private final BloodRequestRepository repository;

    public BloodRequestService(BloodRequestRepository repository) {
        this.repository = repository;
    }

    public BloodRequest createRequest(BloodRequest request) {
        return repository.save(request);
    }

    public List<BloodRequest> getAllRequests() {
        return repository.findAll();
    }
}
