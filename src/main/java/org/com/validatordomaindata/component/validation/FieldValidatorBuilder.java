package org.com.validatordomaindata.component.validation;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class FieldValidatorBuilder<T, R> {
    private final Validator<T> parentValidator;
    private final Function<T, R> getter;
    private final List<ValidationRule<T>> rules = new ArrayList<>();

    private Predicate<R> currentPredicate;
    private String currentMessage;
    private String fieldName;

    public FieldValidatorBuilder(Validator<T> parentValidator, Function<T, R> getter) {
        this.parentValidator = parentValidator;
        this.getter = getter;
        this.fieldName = getter.toString();
    }

    public FieldValidatorBuilder<T, R> notEmpty() {
        this.currentPredicate = value -> {
            if (value == null) return false;
            if (value instanceof String s) return !s.isBlank();
            return true;
        };
        return this;
    }

    public FieldValidatorBuilder<T, R> greaterOrEqual(Number minValue) {
        this.currentPredicate = value -> {
            if (value instanceof Number number) {
                return number.doubleValue() >= minValue.doubleValue();
            }
            return false;
        };
        return this;
    }

    public FieldValidatorBuilder<T, R> isTrue() {
        this.currentPredicate = value -> Boolean.TRUE.equals(value);
        return this;
    }

    public FieldValidatorBuilder<T, R> notNullOrEmptyList() {
        this.currentPredicate = value -> {
            if (value instanceof List<?> list) {
                return list != null && !list.isEmpty();
            }
            return false;
        };
        return this;
    }

    public FieldValidatorBuilder<T, R> withCustom(Predicate<R> predicate) {
        this.currentPredicate = predicate;
        return this;
    }

    public FieldValidatorBuilder<T, R> withMessage(String message) {
        this.currentMessage = message;
        return this;
    }

    public FieldValidatorBuilder<T, R> withFieldName(String fieldName) {
        this.fieldName = fieldName;
        return this;
    }

    public Validator<T> done() {
        if (currentPredicate != null && currentMessage != null) {
            ValidationRule<T> rule = obj -> {
                R value = getter.apply(obj);
                return currentPredicate.test(value) ? null : new ValidationError(fieldName, currentMessage);
            };
            rules.add(rule);
        }
        parentValidator.addRules(rules);
        return parentValidator;
    }
}
