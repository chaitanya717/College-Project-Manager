package com.crm.repository;

import com.crm.entity.Employee;
import com.crm.entity.Lead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface LeadRepository extends JpaRepository<Lead, Long> {
    List<Lead> findByStatus(String status);
    List<Lead> findByAssignedTo(Employee employee);
    List<Lead> findByPriority(String priority);

    @Query("SELECT l FROM Lead l WHERE LOWER(l.name) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(l.email) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(l.company) LIKE LOWER(CONCAT('%',:q,'%'))")
    List<Lead> searchLeads(@Param("q") String query);

    @Query("SELECT l.status, COUNT(l) FROM Lead l GROUP BY l.status")
    List<Object[]> countByStatus();

    @Query("SELECT COUNT(l) FROM Lead l WHERE l.status = :status")
    Long countByStatus(@Param("status") String status);

    @Query("SELECT SUM(l.leadValue) FROM Lead l WHERE l.status = 'CONVERTED'")
    Double totalConvertedValue();

    List<Lead> findByOrderByCreatedAtDesc();
}
