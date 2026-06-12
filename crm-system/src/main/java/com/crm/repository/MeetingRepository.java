package com.crm.repository;

import com.crm.entity.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    List<Meeting> findByCustomerIdOrderByStartTimeDesc(Long customerId);
    List<Meeting> findByStatus(String status);
    List<Meeting> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);
    @Query("SELECT COUNT(m) FROM Meeting m WHERE m.status = 'SCHEDULED' AND m.startTime > CURRENT_TIMESTAMP")
    Long countUpcoming();
}
