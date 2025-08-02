package org.com.validatordomaindata;

import org.com.validatordomaindata.component.validation.ValidationError;
import org.com.validatordomaindata.component.validation.validator.PersonValidator;
import org.com.validatordomaindata.model.Address;
import org.com.validatordomaindata.model.Identification;
import org.com.validatordomaindata.model.Person;

import java.util.List;

public class MainApplication {
    public static void main(String[] args) {
        Address addr1 = new Address("", "");
        Identification id = new Identification("", "");
        Person person = new Person("", 15, false, List.of(addr1), id);

        PersonValidator validator = new PersonValidator();
        List<ValidationError> errors = validator.validate(person);

        System.out.println("--- Nested Object and List Validation Example ---");
        errors.forEach(System.out::println);
    }
}