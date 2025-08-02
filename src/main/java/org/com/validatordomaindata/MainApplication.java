package org.com.validatordomaindata;

import org.com.validatordomaindata.component.validation.ValidationException;
import org.com.validatordomaindata.component.validation.Validator;
import org.com.validatordomaindata.model.Person;

import java.util.List;


public class MainApplication {
    public static void main(String[] args) {
        Person person = new Person("", 15, false, List.of());

        System.out.println("--- Fail Fast: false ---");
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
                .failFast(false)
                .build();

        List<String> allErrors = validator.validate(person);
        allErrors.forEach(System.out::println);

        System.out.println("\n--- Fail Fast: true ---");
        Validator<Person> validatorFailFast = Validator.forClass(Person.class)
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

        List<String> firstErrorOnly = validatorFailFast.validate(person);
        firstErrorOnly.forEach(System.out::println);
    }
}