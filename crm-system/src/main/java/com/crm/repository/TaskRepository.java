package com.crm.repository;

import com.crm.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(String status);
    List<Task> findByAssignedToId(Long employeeId);
    List<Task> findByCustomerId(Long customerId);
    Long countByStatus(String status);
    @Query("SELECT t FROM Task t WHERE t.assignedTo.id = :empId ORDER BY t.dueDate ASC")
    List<Task> findByAssignedToIdOrderByDueDate(Long empId);
}
