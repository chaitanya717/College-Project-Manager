package com.crm.repository;

import com.crm.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByCustomerId(Long customerId);
    List<Feedback> findByIsPublicTrue();
    List<Feedback> findByIsFeaturedTrue();
    @Query("SELECT AVG(f.rating) FROM Feedback f")
    Double averageRating();
    @Query("SELECT f.rating, COUNT(f) FROM Feedback f GROUP BY f.rating")
    List<Object[]> countByRating();
}
