package de.tum.ise.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Exam {
    private Long id;
    private LocalDate date;
    private String s;
    private Professor professor;
    private List<Student> students;

    public Exam(final Long id, final LocalDate date, final String s, final Professor professor) {
        this.id = id;
        this.date = date;
        this.s = s;
        this.professor = professor;
        this.students = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getSubject() {
        return s;
    }

    public Professor getSupervisingProfessor() {
        return professor;
    }

    public List<Student> getParticipatingStudents() {
        return students;
    }

    public void addStudent(Student student) {
        this.students.add(student);
    }

    public void removeStudent(Student student) {
        this.students.remove(student);
    }
}
