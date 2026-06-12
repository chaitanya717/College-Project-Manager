package com.crm.repository;

import com.crm.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByCustomerId(Long customerId);
    List<Document> findByCategory(String category);
    List<Document> findByActiveTrue();
}
