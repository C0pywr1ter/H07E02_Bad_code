package de.tum.ise.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Exam {
    private Long id;
    private LocalDate date;
    private String s;
    private Prof sp;
    private List<S> ps;

    public Exam(final Long id, final LocalDate date, final String s, final Prof sp) {
        this.id = id;
        this.date = date;
        this.s = s;
        this.sp = sp;
        this.ps = new ArrayList<>();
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

    public Prof getSupervisingProfessor() {
        return sp;
    }

    public List<S> getParticipatingStudents() {
        return ps;
    }

    public void addStudent(S student) {
        this.ps.add(student);
    }

    public void removeStudent(S student) {
        this.ps.remove(student);
    }
}
