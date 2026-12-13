package com.example.demo.dto;

import com.example.demo.enums.ApplicationStatus;
import com.example.demo.enums.CardTier;
import java.math.BigDecimal;

public class ApplicationResponse {

    private Long applicationId;
    private ApplicationStatus status;
    private String rejectionReason;
    private Long cardId;
    private CardTier cardTier;
    private BigDecimal creditLimit;
    private String message;

    public ApplicationResponse() {
    }

    public ApplicationResponse(
            Long applicationId,
            ApplicationStatus status,
            String rejectionReason,
            Long cardId,
            CardTier cardTier,
            BigDecimal creditLimit,
            String message) {

        this.applicationId = applicationId;
        this.status = status;
        this.rejectionReason = rejectionReason;
        this.cardId = cardId;
        this.cardTier = cardTier;
        this.creditLimit = creditLimit;
        this.message = message;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public Long getCardId() {
        return cardId;
    }

    public CardTier getCardTier() {
        return cardTier;
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    public String getMessage() {
        return message;
    }
}