package com.crm.repository;

import com.crm.entity.Inquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
    List<Inquiry> findByStatus(String status);
    List<Inquiry> findByCustomerId(Long customerId);
    Long countByStatus(String status);
}
