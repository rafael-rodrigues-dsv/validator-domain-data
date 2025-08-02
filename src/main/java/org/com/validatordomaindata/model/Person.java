package org.com.validatordomaindata.model;

import java.util.List;

public class Person {
    private final String name;
    private final Integer age;
    private final Boolean acceptedTerms;
    private final List<String> addresses;

    public Person(String name, Integer age, Boolean acceptedTerms, List<String> addresses) {
        this.name = name;
        this.age = age;
        this.acceptedTerms = acceptedTerms;
        this.addresses = addresses;
    }

    public String getName() { return name; }
    public Integer getAge() { return age; }
    public Boolean getAcceptedTerms() { return acceptedTerms; }
    public List<String> getAddresses() { return addresses; }
}
