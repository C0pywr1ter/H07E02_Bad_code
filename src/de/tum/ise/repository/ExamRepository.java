package de.tum.ise.repository;

import de.tum.ise.entities.Exam;

import java.util.HashMap;

public class ExamRepository {
    private HashMap<Long, Exam> repository;

    public ExamRepository() {
        this.repository = new HashMap<>();
    }

    public Exam getExamById(Long examID) {
        return this.repository.get(examID);
    }

    public void registerExam(Exam exam) {
        this.repository.put(exam.getId(), exam);
    }

    public void removeExamById(Long examID) {
        this.repository.remove(examID);
    }
}
