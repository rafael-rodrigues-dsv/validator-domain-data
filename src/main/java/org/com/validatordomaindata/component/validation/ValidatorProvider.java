package org.com.validatordomaindata.component.validation;

public interface ValidatorProvider<T> {
    Validator<T> getValidator();
}
