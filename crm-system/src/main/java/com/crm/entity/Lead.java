package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "leads")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    private String phone;
    private String company;
    private String industry;
    private String source; // WEBSITE, REFERRAL, SOCIAL_MEDIA, COLD_CALL, EMAIL, EVENT

    @Column(name = "status")
    private String status; // NEW, CONTACTED, QUALIFIED, PROPOSAL, NEGOTIATION, CONVERTED, LOST

    @Column(name = "priority")
    private String priority; // HIGH, MEDIUM, LOW

    @Column(name = "lead_value")
    private Double leadValue;

    @Column(name = "expected_close_date")
    private LocalDate expectedCloseDate;

    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private Employee assignedTo;

    @Column(name = "notes", length = 2000)
    private String notes;

    @Column(name = "lost_reason")
    private String lostReason;

    @Column(name = "converted_at")
    private LocalDateTime convertedAt;

    @ManyToOne
    @JoinColumn(name = "converted_customer_id")
    private Customer convertedCustomer;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) status = "NEW";
        if (priority == null) priority = "MEDIUM";
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
