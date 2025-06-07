package de.tum.ise.repository;

import de.tum.ise.entities.S;

import java.util.HashMap;

public class SRepo {
    private HashMap<String, S> repo;

    public SRepo() {
        this.repo = new HashMap<>();
    }

    public S getStudentByMatrNr(String matrNr) {
        return this.repo.get(matrNr);
    }

    //TODO Task 3: Is key of the hashmap correct?
    public void addStudent(S student) {
        this.repo.put(null, student);
    }

    public void removeStudentByMatrNr(String matrNr) {
        this.repo.remove(matrNr);
    }

}
