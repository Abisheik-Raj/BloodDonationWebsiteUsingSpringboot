package com.example.abina.blood_donation_scheduler.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.abina.blood_donation_scheduler.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}
