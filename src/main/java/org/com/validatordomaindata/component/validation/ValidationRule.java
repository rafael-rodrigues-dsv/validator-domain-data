package org.com.validatordomaindata.component.validation;

@FunctionalInterface
public interface ValidationRule<T> {
    /**
     * Executes the validation rule.
     * @param object the object to validate
     * @return an error message if invalid, or null if valid
     */
    ValidationError validate(T object);
}
