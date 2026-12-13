package com.example.demo.entity;

import com.example.demo.enums.ApplicationStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String applicantName;

    @Column(unique = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String nationalId;

    private BigDecimal annualIncome;

    private Integer creditScore;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String rejectionReason;

    private LocalDateTime createdAt;

    @OneToOne(mappedBy = "application", cascade = CascadeType.ALL)
    private VirtualCard virtualCard;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getApplicantName() { return applicantName; }
    public String getEmail() { return email; }
    public String getNationalId() { return nationalId; }
    public BigDecimal getAnnualIncome() { return annualIncome; }
    public Integer getCreditScore() { return creditScore; }
    public ApplicationStatus getStatus() { return status; }
    public String getRejectionReason() { return rejectionReason; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public VirtualCard getVirtualCard() { return virtualCard; }

    public void setApplicantName(String applicantName) { this.applicantName = applicantName; }
    public void setEmail(String email) { this.email = email; }
    public void setNationalId(String nationalId) { this.nationalId = nationalId; }
    public void setAnnualIncome(BigDecimal annualIncome) { this.annualIncome = annualIncome; }
    public void setCreditScore(Integer creditScore) { this.creditScore = creditScore; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
    public void setVirtualCard(VirtualCard virtualCard) { this.virtualCard = virtualCard; }
}