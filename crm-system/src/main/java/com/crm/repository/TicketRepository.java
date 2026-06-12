package com.crm.repository;

import com.crm.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Optional<Ticket> findByTicketNumber(String ticketNumber);
    List<Ticket> findByStatus(String status);
    List<Ticket> findByCustomerId(Long customerId);
    List<Ticket> findByPriority(String priority);
    Long countByStatus(String status);
}
