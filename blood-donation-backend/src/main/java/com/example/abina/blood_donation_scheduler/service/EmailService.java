package com.example.abina.blood_donation_scheduler.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Your OTP for Blood Donation Scheduler");
        message.setText("Your OTP is: " + otp);
        mailSender.send(message);
        System.out.println("OTP sent to " + to + ": " + otp);
    }
}
