package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "inquiries")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inquiry {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne @JoinColumn(name = "assigned_to")
    private Employee assignedTo;

    @Column(nullable = false)
    private String subject;

    @Column(name = "description", length = 3000, nullable = false)
    private String description;

    private String category; // PRODUCT, SERVICE, PRICING, TECHNICAL, GENERAL
    private String status; // OPEN, IN_PROGRESS, RESOLVED, CLOSED

    @Column(name = "response", length = 3000)
    private String response;

    @Column(name = "responded_at")
    private LocalDateTime respondedAt;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); if (status == null) status = "OPEN"; }
    @PreUpdate protected void onUpdate() { updatedAt = LocalDateTime.now(); }
}
