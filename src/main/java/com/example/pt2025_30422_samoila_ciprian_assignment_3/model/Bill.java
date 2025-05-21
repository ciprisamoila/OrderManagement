package com.example.pt2025_30422_samoila_ciprian_assignment_3.model;

/**
 * Bill is the main entity used to model the bills
 * It is implemented as a record, having the same fields as the {@link Order} class
 */
public record Bill(Integer id, Integer clientId, Integer productId, Integer quantity, Double value) {
    public Integer getId() {
        return id();
    }

    public Integer getClientId() {
        return clientId();
    }

    public Integer getProductId() {
        return productId();
    }

    public Integer getQuantity() {
        return quantity();
    }

    public Double getValue() {
        return value();
    }
}
