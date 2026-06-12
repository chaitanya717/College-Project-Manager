package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ticket_number", unique = true)
    private String ticketNumber;

    @ManyToOne @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne @JoinColumn(name = "assigned_to")
    private Employee assignedTo;

    @Column(nullable = false)
    private String subject;

    @Column(name = "description", length = 3000, nullable = false)
    private String description;

    private String type; // TECHNICAL, BILLING, GENERAL, BUG
    private String priority; // LOW, MEDIUM, HIGH, URGENT
    private String status; // OPEN, IN_PROGRESS, PENDING, RESOLVED, CLOSED

    @Column(name = "resolution", length = 3000)
    private String resolution;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist protected void onCreate() {
        createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now();
        if (status == null) status = "OPEN"; if (priority == null) priority = "MEDIUM";
        if (ticketNumber == null) ticketNumber = "TKT-" + System.currentTimeMillis();
    }
    @PreUpdate protected void onUpdate() { updatedAt = LocalDateTime.now(); }
}
