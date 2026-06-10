package de.tum.ise.entities;

public class Student extends Person{


    private String matrNr;
    private int semester;


    public Student(String name, int age, String email, String matrNr, int semester) {
        super(name, age, email);
        this.semester = semester;
        this.matrNr = matrNr;
    }

    public int getSemester() {
        return semester;
    }


    public String getMatrNr() {
        return matrNr;
    }



    @Override
    public String toString() {
        return "Student{" +
                "matrNr='" + matrNr + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", semester=" + semester +
                ", email='" + email + '\'' +
                '}';
    }
}
