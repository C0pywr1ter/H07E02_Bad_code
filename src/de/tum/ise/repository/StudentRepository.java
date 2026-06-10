package de.tum.ise.repository;

import de.tum.ise.entities.Student;

import java.util.HashMap;

public class StudentRepository {
    private HashMap<String, Student> repository;

    public StudentRepository() {
        this.repository = new HashMap<>();
    }

    public Student getStudentByMatrNr(String matrNr) {
        return this.repository.get(matrNr);
    }

    //TODO Task 3: Is key of the hashmap correct?
    public void addStudent(Student student) {
        this.repository.put(student.getMatrNr(), student);
    }

    public void removeStudentByMatrNr(String matrNr) {
        this.repository.remove(matrNr);
    }

}
