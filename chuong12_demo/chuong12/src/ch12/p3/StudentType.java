package ch12.p3;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** CREATE TYPE STUDENT_TYPE UNDER PERSON_TYPE */
public class StudentType extends PersonType {
    private String majorCode, studentId, degree;
    private final List<GradeType> transcript = new ArrayList<>();  // [100]

    public StudentType(String name, char sex, LocalDate birth, UsaAddr addr,
                       String majorCode, String studentId, String degree) {
        super(name, sex, birth, addr);
        this.majorCode = majorCode;
        this.studentId = studentId;
        this.degree = degree;
    }

    public void addGrade(GradeType g) { transcript.add(g); }

    /** INSTANCE METHOD GPA(): A=4 … F=0; điểm I, P (indexOf = -1) không tính. */
    public double gpa() {
        return transcript.stream()
                .mapToInt(g -> "FDCBA".indexOf(g.grade()))
                .filter(points -> points >= 0)
                .average().orElse(0);
    }
}
