package de.tum.ise.entities;

public class Professor extends Person{





    private String persNr;

    public Professor(String name, int age, String email, String persNr) {
        super(name, age, email);
        this.persNr = persNr;

    }

    public String getPersNr() {
        return persNr;
    }





    @Override
    public String toString() {
        return "Student{" +
                "matrNr='" + persNr + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +

                ", email='" + email + '\'' +
                '}';
    }
}

