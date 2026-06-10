package de.tum.ise.service;

import de.tum.ise.entities.Exam;
import de.tum.ise.entities.Student;
import de.tum.ise.repository.ExamRepository;
import de.tum.ise.repository.StudentRepository;

import java.util.NoSuchElementException;

public class ExamManagementService {
    private ExamRepository examRepository;
    private StudentRepository studentRepository;

    public ExamManagementService(ExamRepository examRepository, StudentRepository studentRepository) {
        this.examRepository = examRepository;
        this.studentRepository = studentRepository;
    }
      
    //TODO Task 5:throw NoSuchElementException when some objects are not found
    public Student getStudentByMatrNr(String matrNr) {
        if (studentRepository.getStudentByMatrNr(matrNr) == null) {
            throw new NoSuchElementException("MatrNr cannot be null");
        }
        return studentRepository.getStudentByMatrNr(matrNr);
    }

    public void registerStudent(Student student) {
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
        if (examRepository.getExamById(id) == null) {
            throw new NoSuchElementException("Exam ID cannot be null");
        }
        return examRepository.getExamById(id);
    }

    public void registerExam(Exam exam)
    {
        examRepository.registerExam(exam);
    }

    public void removeExamById(Long id) {
        examRepository.removeExamById(id);
    }

    // Helper function
    boolean studentIsNotNull(Student student) {
        return student != null;
    }
}
