package com.example.abina.blood_donation_scheduler.controller;

import com.example.abina.blood_donation_scheduler.model.BloodRequest;
import com.example.abina.blood_donation_scheduler.service.BloodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "http://localhost:3000")
public class BloodRequestController {

    @Autowired
    private BloodRequestService service;

    @PostMapping
    public BloodRequest createRequest(@RequestBody BloodRequest request) {
        return service.createRequest(request);
    }

    @GetMapping
    public List<BloodRequest> getAllRequests() {
        return service.getAllRequests();
    }
}
