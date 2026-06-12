package com.crm.repository;

import com.crm.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByStatus(String status);
    List<Payment> findByCustomerIdOrderByCreatedAtDesc(Long customerId);
    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.status = 'COMPLETED'")
    Double totalCollected();
    @Query("SELECT p.method, SUM(p.amount) FROM Payment p WHERE p.status = 'COMPLETED' GROUP BY p.method")
    List<Object[]> revenueByMethod();
}
