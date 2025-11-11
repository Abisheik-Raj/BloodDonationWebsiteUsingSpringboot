package com.example.abina.blood_donation_scheduler.controller;

import com.example.abina.blood_donation_scheduler.model.User;
import com.example.abina.blood_donation_scheduler.repository.UserRepository;
import com.example.abina.blood_donation_scheduler.service.UserService;
import com.example.abina.blood_donation_scheduler.service.EmailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    private final Random random = new Random();

    public AuthController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    // ✅ Registration endpoint
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        User saved = userService.register(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Registration successful");
        response.put("id", saved.getId());
        response.put("username", saved.getUsername());
        response.put("email", saved.getEmail());

        return ResponseEntity.ok(response);
    }

    // ✅ Login - sends OTP if credentials are valid
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginData) {
        Optional<User> userOpt = userRepository.findByEmail(loginData.getEmail());

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            if (user.getPassword().equals(loginData.getPassword())) {
                int otp = 100000 + random.nextInt(900000);
                user.setOtp(String.valueOf(otp));
                userRepository.save(user);

                emailService.sendOtpEmail(user.getEmail(), String.valueOf(otp));

                // ✅ Include username and id here too
                Map<String, Object> response = new HashMap<>();
                response.put("message", "OTP sent to your email");
                response.put("email", user.getEmail());
                response.put("username", user.getUsername());
                response.put("userId", user.getId());

                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Invalid password"));
            }
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
        }
    }

    // ✅ OTP Verification - confirms login and sends back user info
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> otpData) {
        String email = otpData.get("email");
        String otp = otpData.get("otp");

        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();

            if (otp.equals(user.getOtp())) {
                // Clear OTP after successful verification
                user.setOtp(null);
                userRepository.save(user);

                // ✅ Return all necessary details
                Map<String, Object> response = new HashMap<>();
                response.put("message", "OTP verified successfully");
                response.put("userId", user.getId());
                response.put("username", user.getUsername());
                response.put("email", user.getEmail());

                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("message", "Invalid OTP"));
            }
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
        }
    }
}
