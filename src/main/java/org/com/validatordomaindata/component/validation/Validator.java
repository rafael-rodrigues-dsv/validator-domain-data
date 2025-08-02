package org.com.validatordomaindata.component.validation;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Generic fluent validator that supports multiple rules and fail-fast behavior.
 * @param <T> the type of object to validate
 */
public class Validator<T> {
    private final List<ValidationRule<T>> rules = new ArrayList<>();
    private boolean failFast = false;

    private Validator() {}

    public static <T> Validator<T> forClass(Class<T> clazz) {
        return new Validator<>();
    }

    public <R> FieldValidatorBuilder<T, R> field(Function<T, R> getter) {
        return new FieldValidatorBuilder<>(this, getter);
    }

    public Validator<T> failFast(boolean value) {
        this.failFast = value;
        return this;
    }

    public Validator<T> build() {
        return this;
    }

    protected void addRules(List<ValidationRule<T>> newRules) {
        this.rules.addAll(newRules);
    }

    public List<String> validate(T object) {
        List<String> errors = new ArrayList<>();
        for (ValidationRule<T> rule : rules) {
            String error = rule.validate(object);
            if (error != null) {
                errors.add(error);
                if (failFast) break;
            }
        }
        return errors;
    }

    public void validateAndThrow(T object) {
        List<String> errors = validate(object);
        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }
}
