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

    public <R> Validator<T> nestedList(Function<T, List<R>> getter, ValidatorProvider<R> provider) {
        rules.add(obj -> {
            List<R> list = getter.apply(obj);
            if (list == null) return null;
            for (int i = 0; i < list.size(); i++) {
                List<ValidationError> nestedErrors = provider.getValidator().validate(list.get(i));
                if (!nestedErrors.isEmpty()) {
                    ValidationError first = nestedErrors.get(0);
                    return new ValidationError("[" + i + "]" + "." + first.getField(), first.getMessage());
                }
            }
            return null;
        });
        return this;
    }

    public <R> Validator<T> nested(Function<T, R> getter, ValidatorProvider<R> provider) {
        rules.add(obj -> {
            R nestedObj = getter.apply(obj);
            if (nestedObj == null) return null;
            List<ValidationError> nestedErrors = provider.getValidator().validate(nestedObj);
            if (!nestedErrors.isEmpty()) {
                ValidationError first = nestedErrors.get(0);
                return new ValidationError(first.getField(), first.getMessage());
            }
            return null;
        });
        return this;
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

    public List<ValidationError> validate(T object) {
        List<ValidationError> errors = new ArrayList<>();
        for (ValidationRule<T> rule : rules) {
            ValidationError error = rule.validate(object);
            if (error != null) {
                errors.add(error);
                if (failFast) break;
            }
        }
        return errors;
    }
}