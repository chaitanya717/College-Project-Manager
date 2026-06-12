package com.crm.repository;

import com.crm.entity.Contact;
import com.crm.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    List<Contact> findByCustomer(Customer customer);
    List<Contact> findByCustomerId(Long customerId);
}
