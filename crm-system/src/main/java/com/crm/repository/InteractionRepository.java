package com.crm.repository;

import com.crm.entity.Interaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface InteractionRepository extends JpaRepository<Interaction, Long> {
    List<Interaction> findByCustomerIdOrderByInteractionDateDesc(Long customerId);
    List<Interaction> findByType(String type);
    @Query("SELECT i.type, COUNT(i) FROM Interaction i GROUP BY i.type")
    List<Object[]> countByType();
}
