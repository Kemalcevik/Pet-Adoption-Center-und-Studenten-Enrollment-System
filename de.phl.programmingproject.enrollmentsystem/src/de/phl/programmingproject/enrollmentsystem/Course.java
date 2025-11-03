package de.phl.programmingproject.enrollmentsystem;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String name;
    private List<Student> students = new ArrayList<>();

    public Course(String name) {
        this.name = name;
    }

    public String getInfo() {
        return "Kurs: " + name;
    }

    public void enroll(final Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    public void drop(final Student student) {
        students.remove(student);
    }

    public boolean isStudentEnrolled(final Student student) {
        return students.contains(student);
    }

    public List<Student> getStudents() {
        return students;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Course)) return false;
        return name.equals(((Course) obj).name);
    }
}