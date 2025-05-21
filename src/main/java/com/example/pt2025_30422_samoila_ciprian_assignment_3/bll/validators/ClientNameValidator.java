package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Client;

import java.util.regex.Pattern;

public class ClientNameValidator implements Validator<Client> {
    private static final String NAME_PATTERN = "^[a-zA-Z]{2,}$";
    private static final int MAX_SIZE = 45;

    @Override
    public void validate(Client c) {
        Pattern pattern = Pattern.compile(NAME_PATTERN);
        if (!pattern.matcher(c.getName()).matches() || c.getName().length() > MAX_SIZE) {
            throw new IllegalArgumentException("Name not valid!");
        }
    }
}
