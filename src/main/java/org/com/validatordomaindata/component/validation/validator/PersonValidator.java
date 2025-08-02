package org.com.validatordomaindata.component.validation.validator;

import org.com.validatordomaindata.component.validation.Validator;
import org.com.validatordomaindata.component.validation.ValidatorProvider;
import org.com.validatordomaindata.model.Person;

public class PersonValidator implements ValidatorProvider<Person> {
    @Override
    public Validator<Person> getValidator() {
        return Validator.forClass(Person.class)
                    .field(Person::getName)
                    .withCustom(name -> name != null && name.length() >= 3)
                    .withMessage("Name must be at least 3 characters")
                    .done()
                .field(Person::getAge)
                    .greaterOrEqual(18)
                    .withMessage("Must be 18 or older")
                    .done()
                .field(Person::getAcceptedTerms)
                    .isTrue()
                    .withMessage("Terms must be accepted")
                    .done()
                .field(Person::getAddresses)
                    .notNullOrEmptyList()
                    .withMessage("At least one address is required")
                    .done()
                .failFast(true)
                .build();
    }
}
