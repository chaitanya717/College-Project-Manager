package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "complaints")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Complaint {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne @JoinColumn(name = "assigned_to")
    private Employee assignedTo;

    @Column(nullable = false)
    private String subject;

    @Column(name = "description", length = 3000, nullable = false)
    private String description;

    private String category; // PRODUCT, SERVICE, BILLING, SUPPORT, DELIVERY
    private String severity; // LOW, MEDIUM, HIGH, CRITICAL
    private String status; // OPEN, ASSIGNED, IN_PROGRESS, RESOLVED, CLOSED

    @Column(name = "resolution", length = 3000)
    private String resolution;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @Column(name = "satisfaction_rating")
    private Integer satisfactionRating; // 1-5

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); if (status == null) status = "OPEN"; if (severity == null) severity = "MEDIUM"; }
    @PreUpdate protected void onUpdate() { updatedAt = LocalDateTime.now(); }
}
