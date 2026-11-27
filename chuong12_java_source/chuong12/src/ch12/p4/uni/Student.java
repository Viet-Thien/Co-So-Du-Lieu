package ch12.p4.uni;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/** class Student extends Person (extent Students) */
public class Student extends Person {
    public String className;                 // "Class" là từ khóa của Java
    public Department minorsIn;              // thuộc tính một chiều
    public Department majorsIn;              // relationship, có inverse
    public Set<Grade> completedSections = new HashSet<>();
    public Set<CurrentSection> registeredIn = new HashSet<>();

    public Student(PName name, String ssn, LocalDate birth, Gender sex,
                   String className) {
        super(name, ssn, birth, sex);
        this.className = className;
    }

    public void changeMajor(Department d) {      // Majors_in ↔ Has_majors
        if (majorsIn != null) majorsIn.hasMajors.remove(this);
        majorsIn = d;
        d.hasMajors.add(this);
    }

    public double gpa() {                        // thao tác gpa()
        return completedSections.stream()
                .filter(g -> g.grade.points >= 0)
                .mapToInt(g -> g.grade.points)
                .average().orElse(0.0);
    }

    public void register(CurrentSection s) { // Registered_in ↔ ..._students
        registeredIn.add(s);
        s.registeredStudents.add(this);
    }

    public void assignGrade(Section s, Grade.GradeValues v) {
        new Grade(v, s, this);
    }
}
