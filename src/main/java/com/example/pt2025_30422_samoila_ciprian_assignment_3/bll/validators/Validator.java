package com.example.pt2025_30422_samoila_ciprian_assignment_3.bll.validators;

/**
 * Interface that needs to be implemented by all validators
 * @param <T> the type of object on which we perform the validation
 */
public interface Validator<T> {
    /**
     * Method used for validation. It is overridden by all validators
     * @param t the concrete object on which we perform the validation
     */
    void validate(T t);
}
