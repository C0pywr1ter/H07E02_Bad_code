package de.tum.ise.entities;

public class Professor extends Person{





    private String personalNumber;

    public Professor(String name, int age, String email, String personalNumberr) {
        super(name, age, email);
        this.personalNumber = personalNumberr;

    }

    public String getPersonalNumber() {
        return personalNumber;
    }






}

