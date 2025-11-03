package de.phl.programmingproject.enrollmentsystem;



public class Main {
    public static void main(String[] args) {
        // 1. Student und Course erstellen
        Student john = new Student("John Doe", "12345");
        Course cs = new Course("Introduction to Computer Science");

        // 2. Informationen ausgeben
        System.out.println(john.getInfo());
        System.out.println(cs.getInfo());

        // 3. Einschreiben und Enrollment speichern
        Enrollment enrollment1 = john.enroll(cs);

        // 4. Informationen erneut ausgeben
        System.out.println(john.getInfo());
        System.out.println(cs.getInfo());

        // 5. Enrollment-Info ausgeben
        System.out.println(enrollment1.getInfo());

        // 6. Note setzen
        enrollment1.setGrade(4.0);

        // 7. Enrollment-Info erneut ausgeben
        System.out.println(enrollment1.getInfo());

        // 8. Zweiter Kurs
        Course oop = new Course("Object-Oriented Programming");
       

        // 9. Liste der Kurse des Studenten
        System.out.println("Kurse von John Doe:");
        for (Course c : john.getCourses()) {
            System.out.println(c.getInfo());
        }

        // 10. Liste der Studenten im ersten Kurs
        System.out.println("studenten in Introduction to Computer Science:");
        for (Student s : cs.getStudents()) {
            System.out.println(s.getInfo());
        }

        // 11. Student aus dem ersten Kurs streichen
        john.drop(cs);

        // 12. Studentenliste erneut ausgeben
        System.out.println("studenten in Introduction to Computer Science nach dem Drop:");
        for (Student s : cs.getStudents()) {
            System.out.println(s.getInfo());
        }
    }
}