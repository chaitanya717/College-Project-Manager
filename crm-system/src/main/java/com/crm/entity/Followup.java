package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "followups")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Followup {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne @JoinColumn(name = "lead_id")
    private Lead lead;

    @ManyToOne @JoinColumn(name = "employee_id")
    private Employee employee;

    @Column(nullable = false)
    private String subject;

    private String type; // CALL, EMAIL, MEETING, SMS
    private String status; // PENDING, COMPLETED, OVERDUE, CANCELLED

    @Column(name = "due_date", nullable = false)
    private LocalDateTime dueDate;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "notes", length = 2000)
    private String notes;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); if (status == null) status = "PENDING"; }
}
