package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Product;

public class ProductStockValidator implements Validator<Product> {
    private static final int MAX_STOCK = 100_000;

    @Override
    public void validate(Product p) {
        if (p.getStock() <= 0 || p.getStock() > MAX_STOCK) {
            throw new IllegalArgumentException("Stock not valid!");
        }
    }
}
