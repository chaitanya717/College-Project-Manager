package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "quotation_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuotationItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "quotation_id", nullable = false)
    private Quotation quotation;

    private String itemType; // PRODUCT, SERVICE
    private String itemName;
    private String description;
    private Integer quantity = 1;
    private Double unitPrice;
    private Double taxRate = 0.0;
    private Double totalPrice;

    @PrePersist @PreUpdate
    protected void calculateTotal() {
        if (unitPrice != null && quantity != null) {
            double subtotal = unitPrice * quantity;
            double tax = subtotal * (taxRate != null ? taxRate / 100 : 0);
            totalPrice = subtotal + tax;
        }
    }
}
