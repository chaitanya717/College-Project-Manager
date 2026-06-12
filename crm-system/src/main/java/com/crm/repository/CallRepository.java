package com.crm.repository;

import com.crm.entity.Call;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface CallRepository extends JpaRepository<Call, Long> {
    List<Call> findByCustomerIdOrderByCallDateDesc(Long customerId);
    List<Call> findByStatus(String status);
    List<Call> findByEmployeeId(Long employeeId);
    @Query("SELECT COUNT(c) FROM Call c WHERE c.status = 'COMPLETED'")
    Long countCompleted();
}
