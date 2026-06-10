package de.tum.ise.repository;

import de.tum.ise.entities.Student;

import java.util.HashMap;

public class StudentRepository {
    private HashMap<String, Student> repo;

    public StudentRepository() {
        this.repo = new HashMap<>();
    }

    public Student getStudentByMatrNr(String matrNr) {
        return this.repo.get(matrNr);
    }

    //TODO Task 3: Is key of the hashmap correct?
    public void addStudent(Student student) {
        this.repo.put(student.getMatrNr(), student);
    }

    public void removeStudentByMatrNr(String matrNr) {
        this.repo.remove(matrNr);
    }

}
