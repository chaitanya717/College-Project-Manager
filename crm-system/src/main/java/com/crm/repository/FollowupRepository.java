package com.crm.repository;

import com.crm.entity.Followup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

public interface FollowupRepository extends JpaRepository<Followup, Long> {
    List<Followup> findByStatus(String status);
    List<Followup> findByEmployeeId(Long employeeId);
    List<Followup> findByDueDateBeforeAndStatus(LocalDateTime date, String status);
    @Query("SELECT COUNT(f) FROM Followup f WHERE f.status = 'PENDING'")
    Long countPending();
}
