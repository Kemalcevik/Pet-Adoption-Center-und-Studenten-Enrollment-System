package de.phl.programmingproject.enrollmentsystem;

import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;

public class Student {
    private String name;
    private String id;
    private Set<Enrollment> enrollments = new HashSet<>();

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getInfo() {
        return "Name: " + name + ", ID: " + id;
    }

    public Enrollment enroll(final Course course) {
        Enrollment enrollment = new Enrollment(this, course);
        enrollments.add(enrollment);
        course.enroll(this);
        return enrollment;
    }

    public void drop(final Course course) {
        enrollments.removeIf(en -> en.getCourse().equals(course));
        course.drop(this);
    }

    public boolean isEnrolledIn(final Course course) {
        return enrollments.stream().anyMatch(en -> en.getCourse().equals(course));
    }

    public List<Course> getCourses() {
        List<Course> courses = new ArrayList<>();
        for (Enrollment en : enrollments) {
            courses.add(en.getCourse());
        }
        return courses;
    }
}
