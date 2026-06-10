package de.tum.ise.repository;

import de.tum.ise.entities.Exam;

import java.util.HashMap;

public class ExamRepository {
    private HashMap<Long, Exam> repo;

    public ExamRepository() {
        this.repo = new HashMap<>();
    }

    public Exam getExamById(Long examID) {
        return this.repo.get(examID);
    }

    public void registerExam(Exam exam) {
        this.repo.put(exam.getId(), exam);
    }

    public void removeExamById(Long examID) {
        this.repo.remove(examID);
    }
}
