package com.crm.repository;

import com.crm.entity.Quotation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface QuotationRepository extends JpaRepository<Quotation, Long> {
    List<Quotation> findByStatus(String status);
    List<Quotation> findByCustomerIdOrderByCreatedAtDesc(Long customerId);
    @Query("SELECT SUM(q.totalAmount) FROM Quotation q WHERE q.status = 'ACCEPTED'")
    Double totalAcceptedValue();
}
