package org.com.validatordomaindata;

import org.com.validatordomaindata.component.validation.validator.PersonValidator;
import org.com.validatordomaindata.model.Person;

import java.util.List;


public class MainApplication {
    public static void main(String[] args) {
        Person person = new Person("", 15, false, List.of());

        PersonValidator validator = new PersonValidator();
        List<String> errors = validator.getValidator().validate(person);

        System.out.println("--- Fail Fast with Validator Interface ---");
        errors.forEach(System.out::println);
    }
}