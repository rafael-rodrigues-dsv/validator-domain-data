package org.com.validatordomaindata.component.validation;


import java.util.List;

/**
 * Thrown when validation fails and one or more errors are found.
 */
public class ValidationException extends RuntimeException {
    private final List<String> errors;

    public ValidationException(List<String> errors) {
        super("Validation failed");
        this.errors = List.copyOf(errors);
    }

    public List<String> getErrors() {
        return errors;
    }

    @Override
    public String getMessage() {
        return String.join("; ", errors);
    }
}
