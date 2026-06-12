package com.crm.repository;

import com.crm.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByStatus(String status);
    List<Complaint> findByCustomerId(Long customerId);
    List<Complaint> findBySeverity(String severity);
    Long countByStatus(String status);
}
