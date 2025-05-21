package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Product;

public class ProductPriceValidator implements Validator<Product> {
    private static final double MAX_PRICE = 100_000;

    @Override
    public void validate(Product p) {
        if (p.getPrice() <= 0 || p.getPrice() > MAX_PRICE) {
            throw new IllegalArgumentException("Price not valid!");
        }
    }
}
