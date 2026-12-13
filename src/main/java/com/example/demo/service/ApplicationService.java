
package com.example.demo.service;

import com.example.demo.dto.ApplicationRequest;
import com.example.demo.dto.ApplicationResponse;
import com.example.demo.entity.Application;
import com.example.demo.entity.VirtualCard;
import com.example.demo.enums.ApplicationStatus;
import com.example.demo.enums.CardTier;
import com.example.demo.repository.ApplicationRepository;
import com.example.demo.repository.VirtualCardRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDate;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final VirtualCardRepository virtualCardRepository;

    private final SecureRandom secureRandom = new SecureRandom();

    public ApplicationService(
            ApplicationRepository applicationRepository,
            VirtualCardRepository virtualCardRepository) {

        this.applicationRepository = applicationRepository;
        this.virtualCardRepository = virtualCardRepository;
    }

    @Transactional
    public ApplicationResponse submitApplication(ApplicationRequest request) {

        // Reject duplicate National ID if an approved application exists
        if (applicationRepository.existsByNationalIdAndStatus(
                request.getNationalId(),
                ApplicationStatus.APPROVED)) {

            throw new RuntimeException(
                    "An approved application already exists for this National ID");
        }

        Application application = new Application();

        application.setApplicantName(request.getApplicantName());
        application.setEmail(request.getEmail());
        application.setNationalId(request.getNationalId());
        application.setAnnualIncome(request.getAnnualIncome());
        application.setCreditScore(request.getCreditScore());

        // Eligibility evaluation
        if (request.getCreditScore() < 600
                || request.getAnnualIncome().compareTo(
                        new BigDecimal("20000")) < 0) {

            application.setStatus(ApplicationStatus.REJECTED);

            String reason = "";

            if (request.getCreditScore() < 600) {
                reason = "Credit score must be at least 600";
            }

            if (request.getAnnualIncome().compareTo(
                    new BigDecimal("20000")) < 0) {

                if (!reason.isEmpty()) {
                    reason += "; ";
                }

                reason += "Annual income must be at least 20000";
            }

            application.setRejectionReason(reason);

            Application savedApplication =
                    applicationRepository.save(application);

            return new ApplicationResponse(
                    savedApplication.getId(),
                    savedApplication.getStatus(),
                    savedApplication.getRejectionReason(),
                    null,
                    null,
                    null,
                    "Application rejected"
            );
        }

        // Approve eligible application
        application.setStatus(ApplicationStatus.APPROVED);
        application.setRejectionReason(null);

        applicationRepository.save(application);

        // Select card tier and limit
        CardTier tier;
        BigDecimal creditLimit;

        if (request.getAnnualIncome().compareTo(
                new BigDecimal("80000")) >= 0) {

            tier = CardTier.PREMIUM;
            creditLimit = new BigDecimal("10000");

        } else {

            tier = CardTier.STANDARD;
            creditLimit = new BigDecimal("3000");
        }

        // Generate virtual card
        VirtualCard card = new VirtualCard();

        card.setCardNumber(generateCardNumber());
        card.setCvv(generateCvv());
        card.setExpiryDate(LocalDate.now().plusYears(5));
        card.setTier(tier);
        card.setCreditLimit(creditLimit);
        card.setActive(false);
        card.setApplication(application);

        application.setVirtualCard(card);

        VirtualCard savedCard = virtualCardRepository.save(card);

        return new ApplicationResponse(
                application.getId(),
                application.getStatus(),
                null,
                savedCard.getId(),
                savedCard.getTier(),
                savedCard.getCreditLimit(),
                "Application approved and virtual card created"
        );
    }

    private String generateCardNumber() {

        String cardNumber;

        do {
            StringBuilder number = new StringBuilder();

            for (int i = 0; i < 16; i++) {
                number.append(secureRandom.nextInt(10));
            }

            cardNumber = number.toString();

        } while (virtualCardRepository.existsByCardNumber(cardNumber));

        return cardNumber;
    }

    private String generateCvv() {

        int cvv = secureRandom.nextInt(1000);

        return String.format("%03d", cvv);
    }
}
