package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "meetings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Meeting {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne @JoinColumn(name = "employee_id")
    private Employee employee;

    @Column(nullable = false)
    private String title;

    private String type; // IN_PERSON, VIDEO_CALL, PHONE

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time")
    private LocalDateTime endTime;

    private String location;
    private String status; // SCHEDULED, COMPLETED, CANCELLED, POSTPONED

    @Column(name = "agenda", length = 2000)
    private String agenda;

    @Column(name = "minutes", length = 3000)
    private String minutes;

    @Column(name = "action_items", length = 2000)
    private String actionItems;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); if (status == null) status = "SCHEDULED"; }
}
