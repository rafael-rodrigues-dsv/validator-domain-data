package org.com.validatordomaindata;

import org.com.validatordomaindata.component.validation.ValidationException;
import org.com.validatordomaindata.component.validation.Validator;
import org.com.validatordomaindata.model.Person;

import java.util.List;

public class MainApplication {
    public static void main(String[] args) {
        Person person = new Person("", 15, false, List.of());

        Validator<Person> validator = Validator.forClass(Person.class)
                    .field(Person::getName)
                    .notEmpty()
                    .withMessage("Name is required")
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

        validator.validate(person);
        System.out.println("Person is valid.");
    }
}