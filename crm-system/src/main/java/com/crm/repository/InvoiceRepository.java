package com.crm.repository;

import com.crm.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    List<Invoice> findByStatus(String status);
    List<Invoice> findByCustomerIdOrderByCreatedAtDesc(Long customerId);
    @Query("SELECT SUM(i.paidAmount) FROM Invoice i")
    Double totalPaidAmount();
    @Query("SELECT SUM(i.balanceDue) FROM Invoice i WHERE i.status != 'CANCELLED'")
    Double totalBalanceDue();
}
