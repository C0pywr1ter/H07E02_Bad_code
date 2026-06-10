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

    public Student getStudentByMatrNr(String matrNr) {
        if (matrNr == null) {
            throw new NoSuchElementException("MatrNr cannot be null");
        }
        Student student = studentRepository.getStudentByMatrNr(matrNr);
        if (student == null) {
            throw new NoSuchElementException("Student not found");
        }
        return student;
    }

    public void registerStudent(Student student) {
        if (student == null) {
            throw new NoSuchElementException("Student cannot be null");
        }
        studentRepository.addStudent(student);
        System.out.println("Student has been registered successfully.");
    }

    public void removeStudentByMatrNr(String matrNr) {
        if (matrNr == null) {
            throw new NoSuchElementException("MatrNr cannot be null");
        }
        Student student = studentRepository.getStudentByMatrNr(matrNr);
        if (student == null) {
            throw new NoSuchElementException("Student not found");
        }
        studentRepository.removeStudentByMatrNr(matrNr);
        System.out.println("Student has been removed successfully.");
    }

    public Exam getExamById(Long id) {
        if (id == null) {
            throw new NoSuchElementException("Exam ID cannot be null");
        }
        Exam exam = examRepository.getExamById(id);
        if (exam == null) {
            throw new NoSuchElementException("Exam not found");
        }
        return exam;
    }

    public void registerExam(Exam exam) {
        if (exam == null) {
            throw new NoSuchElementException("Exam cannot be null");
        }
        examRepository.registerExam(exam);
    }

    public void removeExamById(Long id) {
        if (id == null) {
            throw new NoSuchElementException("Exam ID cannot be null");
        }
        Exam exam = examRepository.getExamById(id);
        if (exam == null) {
            throw new NoSuchElementException("Exam not found");
        }
        examRepository.removeExamById(id);
    }
}