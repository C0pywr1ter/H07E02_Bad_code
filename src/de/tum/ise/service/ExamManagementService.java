package de.tum.ise.service;

import de.tum.ise.entities.Exam;
import de.tum.ise.entities.S;
import de.tum.ise.repository.ExamRepository;
import de.tum.ise.repository.SRepo;

public class ExamManagementService {
    private ExamRepository examRepository;
    private SRepo studentRepository;

    public ExamManagementService(ExamRepository examRepository, SRepo studentRepository) {
        this.examRepository = examRepository;
        this.studentRepository = studentRepository;
    }
      
    //TODO Task 5:throw NoSuchElementException when some objects are not found
    public S getStudentByMatrNr(String matrNr) {
        return studentRepository.getStudentByMatrNr(matrNr);
    }

    public void registerStudent(S student) {
        if (studentIsNotNull(student)) {
            studentRepository.addStudent(student);
            System.out.println("Student has been registered successfully.");
        }
    }

    public void removeStudentByMatrNr(String matrNr) {
        studentRepository.removeStudentByMatrNr(matrNr);
        System.out.println("Student has been removed successfully.");
    }

    //TODO Task 5: Implement the method and throw NoSuchElementException when some objects are not found
    public Exam getExamById(Long id) {
        throw new RuntimeException("Not yet implemented");
    }

    public void registerExam(Exam exam) {
        throw new RuntimeException("Not yet implemented");
    }

    public void removeExamById(Long id) {
        throw new RuntimeException("Not yet implemented");
    }

    // Helper function
    boolean studentIsNotNull(S student) {
        return student != null;
    }
}
