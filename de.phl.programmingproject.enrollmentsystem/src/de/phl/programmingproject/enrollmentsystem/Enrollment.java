package de.phl.programmingproject.enrollmentsystem;

public class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = 0.0;
    }

    public String getInfo() {
        return "Student: " + student.getInfo() + ", Kurs: " + course.getInfo() + ", Note: " + grade;
    }

    public void setGrade(final double grade) {
        this.grade = grade;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }
}