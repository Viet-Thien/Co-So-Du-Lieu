package ch12.p4.uni;

import java.util.HashSet;
import java.util.Set;

/** class Current_section extends Section */
public class CurrentSection extends Section {
    public Set<Student> registeredStudents = new HashSet<>();

    public CurrentSection(int secNo, String year, Quarter qtr, Course c) {
        super(secNo, year, qtr, c);
    }

    public void registerStudent(Student s) { s.register(this); }
}
