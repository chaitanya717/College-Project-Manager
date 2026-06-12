package com.crm.repository;

import com.crm.entity.Customer;
import com.crm.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByUserId(Long userId);
    List<Customer> findByActiveTrue();
    List<Customer> findBySegment(String segment);
    List<Customer> findByAssignedEmployee(Employee employee);
    List<Customer> findByCity(String city);
    List<Customer> findByCountry(String country);

    @Query("SELECT c FROM Customer c WHERE c.active = true AND (LOWER(c.user.name) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(c.user.email) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(c.companyName) LIKE LOWER(CONCAT('%',:q,'%')))")
    List<Customer> searchCustomers(@Param("q") String query);

    @Query("SELECT COUNT(c) FROM Customer c WHERE c.active = true")
    Long countActiveCustomers();

    @Query("SELECT c.segment, COUNT(c) FROM Customer c WHERE c.active = true GROUP BY c.segment")
    List<Object[]> countBySegment();

    @Query("SELECT SUM(c.totalRevenue) FROM Customer c WHERE c.active = true")
    Double totalRevenue();
}
