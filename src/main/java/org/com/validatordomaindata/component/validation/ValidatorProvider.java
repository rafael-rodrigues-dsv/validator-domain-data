package org.com.validatordomaindata.component.validation;

import java.util.List;

public interface ValidatorProvider<T> {
    Validator<T> getValidator();

    default List<ValidationError> validate(T object) {
        return getValidator().validate(object);
    }
}
