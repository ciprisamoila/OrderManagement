package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Client;

import java.util.regex.Pattern;

public class EmailValidator implements Validator<Client> {
    private static final String EMAIL_PATTERN = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
    private static final int MAX_SIZE = 45;

    public void validate(Client c) {
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);
        if (!pattern.matcher(c.getEmail()).matches() || c.getEmail().length() > MAX_SIZE) {
            throw new IllegalArgumentException("Email not valid!");
        }
    }

}
