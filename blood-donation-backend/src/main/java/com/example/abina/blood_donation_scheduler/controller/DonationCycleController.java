package com.example.abina.blood_donation_scheduler.controller;

import com.example.abina.blood_donation_scheduler.model.DonationCycle;
import com.example.abina.blood_donation_scheduler.service.DonationCycleService;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/donations")
@CrossOrigin(origins = "http://localhost:3000")
public class DonationCycleController {

    @Autowired
    private DonationCycleService donationCycleService;

    @PostMapping
    public DonationCycle createDonation(@RequestBody DonationCycle donation) {
        return donationCycleService.createDonation(donation);
    }

    @GetMapping
    public List<DonationCycle> getAllDonations() {
        return donationCycleService.getAllDonations();
    }

    @GetMapping("/user/{userId}")
    public List<DonationCycle> getDonationsByUser(@PathVariable Long userId) {
        return donationCycleService.getDonationsByUser(userId);
    }

    // ✅ Get donations by email
    @GetMapping("/email/{email}")
    public List<DonationCycle> getDonationsByEmail(@PathVariable String email) {
        return donationCycleService.getDonationsByEmail(email);
    }

    // ✅ Generate a single certificate showing total donation count
    @GetMapping("/certificate/{email}")
    public void generateCertificate(@PathVariable String email, HttpServletResponse response) throws IOException {
        List<DonationCycle> donations = donationCycleService.getDonationsByEmail(email);
        int totalDonations = donations.size();

        // No donations case
        if (totalDonations == 0) {
            response.setContentType("text/plain");
            response.getWriter().write("No donations found for this email.");
            return;
        }

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=donation_certificate.pdf");

        try {
            Document document = new Document();
            PdfWriter.getInstance(document, response.getOutputStream());
            document.open();

            // --- Title ---
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 22, Font.BOLD, BaseColor.RED);
            Paragraph title = new Paragraph("Chennai Blood Donation Organization", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(Chunk.NEWLINE);
            Font subTitleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Paragraph subTitle = new Paragraph("Certificate of Appreciation", subTitleFont);
            subTitle.setAlignment(Element.ALIGN_CENTER);
            document.add(subTitle);

            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);

            // --- Body ---
            Font bodyFont = new Font(Font.FontFamily.HELVETICA, 14);
            Paragraph content = new Paragraph(
                    "This certificate is proudly presented to:\n\n" +
                            email + "\n\n" +
                            "for their invaluable contribution to saving lives through blood donation.\n\n" +
                            "You have successfully completed a total of " + totalDonations + " donation(s).\n\n" +
                            "We deeply appreciate your compassion and dedication to the community.",
                    bodyFont);
            content.setAlignment(Element.ALIGN_CENTER);
            document.add(content);

            document.add(Chunk.NEWLINE);
            document.add(new Paragraph("Date: " + LocalDate.now(), bodyFont));
            document.add(new Paragraph("Authorized by: Chennai Blood Donation Organization", bodyFont));

            document.close();

        } catch (DocumentException e) {
            e.printStackTrace();
        }
    }
}
