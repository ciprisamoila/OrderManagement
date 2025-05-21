package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Client;
import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Product;

import java.util.regex.Pattern;

public class ProductNameValidator implements Validator<Product> {
    private static final String NAME_PATTERN = "^[a-zA-Z0-9]{2,}$";
    private static final int MAX_SIZE = 45;

    @Override
    public void validate(Product p) {
        Pattern pattern = Pattern.compile(NAME_PATTERN);
        if (!pattern.matcher(p.getName()).matches() || p.getName().length() > MAX_SIZE) {
            throw new IllegalArgumentException("Name not valid!");
        }
    }
}
