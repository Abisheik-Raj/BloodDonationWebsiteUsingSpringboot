package com.example.abina.blood_donation_scheduler.service;

import com.example.abina.blood_donation_scheduler.model.User;
import com.example.abina.blood_donation_scheduler.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User register(User user) {
        User savedUser = repository.save(user);
        System.out.println("REGISTERED USER: " + savedUser);
        return savedUser;
    }

    public Optional<User> login(String email, String password) {
        Optional<User> user = repository.findByEmail(email);
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            System.out.println("LOGIN SUCCESS: " + user.get());
            return user;
        } else {
            System.out.println("LOGIN FAILED for email: " + email);
            return Optional.empty();
        }
    }
}
