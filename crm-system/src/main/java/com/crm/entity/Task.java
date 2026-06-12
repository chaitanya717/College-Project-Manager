package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    private String type; // CALL, EMAIL, MEETING, FOLLOW_UP, OTHER
    private String priority; // LOW, MEDIUM, HIGH, URGENT
    private String status; // PENDING, IN_PROGRESS, COMPLETED, CANCELLED

    @ManyToOne @JoinColumn(name = "assigned_to")
    private Employee assignedTo;

    @ManyToOne @JoinColumn(name = "assigned_by")
    private Employee assignedBy;

    @ManyToOne @JoinColumn(name = "customer_id")
    private Customer customer;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "notes", length = 2000)
    private String notes;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); if (status == null) status = "PENDING"; if (priority == null) priority = "MEDIUM"; }
    @PreUpdate protected void onUpdate() { updatedAt = LocalDateTime.now(); }
}
