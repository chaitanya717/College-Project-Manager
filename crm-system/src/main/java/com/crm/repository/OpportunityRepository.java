package com.crm.repository;

import com.crm.entity.Opportunity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface OpportunityRepository extends JpaRepository<Opportunity, Long> {
    List<Opportunity> findByStage(String stage);
    @Query("SELECT o.stage, COUNT(o), SUM(o.value) FROM Opportunity o GROUP BY o.stage")
    List<Object[]> pipelineSummary();
    @Query("SELECT SUM(o.value) FROM Opportunity o WHERE o.stage = 'CLOSED_WON'")
    Double totalWonValue();
    List<Opportunity> findByOrderByCreatedAtDesc();
}
