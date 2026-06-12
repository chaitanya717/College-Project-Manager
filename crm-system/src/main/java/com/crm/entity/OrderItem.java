package com.crm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    private String itemType; // PRODUCT, SERVICE
    private String itemName;
    private String description;
    private Integer quantity = 1;
    private Double unitPrice;
    private Double discountPercent = 0.0;
    private Double taxRate = 0.0;
    private Double totalPrice;

    @PrePersist @PreUpdate
    protected void calculateTotal() {
        if (unitPrice != null && quantity != null) {
            double subtotal = unitPrice * quantity;
            double discount = subtotal * (discountPercent != null ? discountPercent / 100 : 0);
            double afterDiscount = subtotal - discount;
            double tax = afterDiscount * (taxRate != null ? taxRate / 100 : 0);
            totalPrice = afterDiscount + tax;
        }
    }
}
