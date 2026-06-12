package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "interactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Interaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne @JoinColumn(name = "employee_id")
    private Employee employee;

    @Column(nullable = false)
    private String type; // CALL, EMAIL, MEETING, CHAT, VISIT

    @Column(nullable = false)
    private String subject;

    @Column(name = "description", length = 2000)
    private String description;

    @Column(name = "outcome", length = 1000)
    private String outcome;

    @Column(name = "interaction_date")
    private LocalDateTime interactionDate;

    @Column(name = "follow_up_required")
    private boolean followUpRequired = false;

    @Column(name = "follow_up_date")
    private LocalDateTime followUpDate;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); if (interactionDate == null) interactionDate = LocalDateTime.now(); }
}
