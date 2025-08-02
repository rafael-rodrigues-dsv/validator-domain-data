package org.com.validatordomaindata.component.validation;


import java.util.List;

/**
 * Thrown when validation fails and one or more errors are found.
 */
public class ValidationException extends RuntimeException {
    private final List<ValidationError> errors;

    public ValidationException(List<ValidationError> errors) {
        super("Validation failed");
        this.errors = List.copyOf(errors);
    }

    public List<ValidationError> getErrors() {
        return errors;
    }

    @Override
    public String getMessage() {
        return errors.stream().map(ValidationError::toString).reduce((a, b) -> a + "; " + b).orElse("");
    }
}