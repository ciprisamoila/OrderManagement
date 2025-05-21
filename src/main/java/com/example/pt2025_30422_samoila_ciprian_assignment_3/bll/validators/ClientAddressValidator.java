package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.model.Client;

import java.util.regex.Pattern;

public class ClientAddressValidator implements Validator<Client> {
    private static final int MIN_SIZE = 10;
    private static final int MAX_SIZE = 256;

    @Override
    public void validate(Client c) {
        if (c.getAddress().length() < MIN_SIZE || c.getAddress().length() > MAX_SIZE) {
            throw new IllegalArgumentException("Address not valid!");
        }
    }
}
