package ch12.p2.hier;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** STUDENT subtype-of PERSON */
public class Student extends Person {
    public static final List<Student> ALL_STUDENTS = new ArrayList<>();

    private String major;
    private double gpa;

    public Student(String name, String ssn, LocalDate birth,
                   String major, double gpa) {
        super(name, ssn, birth);
        this.major = major;
        this.gpa = gpa;
        ALL_STUDENTS.add(this);
    }

    public String getMajor() { return major; }
    public double getGpa()   { return gpa; }
}
