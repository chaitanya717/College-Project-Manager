package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "calls")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Call {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne @JoinColumn(name = "employee_id")
    private Employee employee;

    private String direction; // INBOUND, OUTBOUND
    private String status; // COMPLETED, MISSED, SCHEDULED, CANCELLED
    private String subject;

    @Column(name = "call_date")
    private LocalDateTime callDate;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(name = "notes", length = 2000)
    private String notes;

    @Column(name = "recording_url")
    private String recordingUrl;

    @Column(name = "follow_up_required")
    private boolean followUpRequired = false;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); if (status == null) status = "SCHEDULED"; if (direction == null) direction = "OUTBOUND"; }
}
