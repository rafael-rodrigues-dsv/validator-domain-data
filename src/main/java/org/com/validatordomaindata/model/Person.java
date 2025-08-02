package org.com.validatordomaindata.model;

import java.util.List;

public class Person {
    private final String name;
    private final Integer age;
    private final Boolean acceptedTerms;
    private final List<Address> addresses;
    private final Identification identification;

    public Person(String name, Integer age, Boolean acceptedTerms, List<Address> addresses, Identification identification) {
        this.name = name;
        this.age = age;
        this.acceptedTerms = acceptedTerms;
        this.addresses = addresses;
        this.identification = identification;
    }

    public String getName() { return name; }
    public Integer getAge() { return age; }
    public Boolean getAcceptedTerms() { return acceptedTerms; }
    public List<Address> getAddresses() { return addresses; }
    public Identification getIdentification() { return identification; }
}
