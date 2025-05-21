package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Order;

public class OrderQuantityValidator implements Validator<Order> {
    private static final int MAX_QUANTITY = 1000;

    @Override
    public void validate(Order o) {
        if (o.getQuantity() <= 0 || o.getQuantity() > MAX_QUANTITY) {
            throw new IllegalArgumentException("Quantity not valid!");
        }
    }
}
