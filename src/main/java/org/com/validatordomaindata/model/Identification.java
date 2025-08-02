package org.com.validatordomaindata.model;

public class Identification {
    private final String type;
    private final String number;

    public Identification(String type, String number) {
        this.type = type;
        this.number = number;
    }

    public String getType() { return type; }
    public String getNumber() { return number; }
}

