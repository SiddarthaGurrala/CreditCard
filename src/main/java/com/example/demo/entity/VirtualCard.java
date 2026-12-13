package com.example.demo.entity;

import com.example.demo.enums.CardTier;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "virtual_cards")
public class VirtualCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String cardNumber;

    private String cvv;

    private LocalDate expiryDate;

    @Enumerated(EnumType.STRING)
    private CardTier tier;

    private BigDecimal creditLimit;

    private boolean active = false;

    private String pinHash;

    @OneToOne
    @JoinColumn(name = "application_id", unique = true)
    private Application application;

    public Long getId() {
        return id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCvv() {
        return cvv;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public CardTier getTier() {
        return tier;
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    public boolean isActive() {
        return active;
    }

    public String getPinHash() {
        return pinHash;
    }

    public Application getApplication() {
        return application;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setTier(CardTier tier) {
        this.tier = tier;
    }

    public void setCreditLimit(BigDecimal creditLimit) {
        this.creditLimit = creditLimit;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setPinHash(String pinHash) {
        this.pinHash = pinHash;
    }

    public void setApplication(Application application) {
        this.application = application;
    }
}