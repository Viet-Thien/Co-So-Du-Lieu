package ch12.p4.uni;

import ch12.p4.odmg.InMemoryDatabase;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Các extent của UNIVERSITY; extent con luôn là tập con của extent cha. */
public class UniversityDb {
    public final List<Person> PERSONS = new ArrayList<>();
    public final List<Faculty> FACULTY = new ArrayList<>();
    public final List<Student> STUDENTS = new ArrayList<>();
    public final List<GradStudent> GRAD_STUDENTS = new ArrayList<>();
    public final List<Department> DEPARTMENTS = new ArrayList<>();
    public final List<Course> COURSES = new ArrayList<>();
    public final List<Section> SECTIONS = new ArrayList<>();
    public final InMemoryDatabase db = new InMemoryDatabase();

    /** extent … key Ssn: mỗi Ssn chỉ một đối tượng Person. */
    public final Map<String, Person> bySsn = new LinkedHashMap<>();
    /** extent … key Dname. */
    public final Map<String, Department> byDname = new LinkedHashMap<>();

    private void checkKey(Person p) {
        if (p.ssn == null) return;
        if (bySsn.putIfAbsent(p.ssn, p) != null)
            throw new IllegalStateException("Vi phạm key: trùng Ssn " + p.ssn);
    }

    public Faculty add(Faculty f) {
        checkKey(f);
        FACULTY.add(f);
        PERSONS.add(f);
        return f;
    }
    public Student add(Student s) {
        checkKey(s);
        STUDENTS.add(s);
        PERSONS.add(s);
        return s;
    }
    public GradStudent add(GradStudent g) {
        checkKey(g);
        GRAD_STUDENTS.add(g);
        STUDENTS.add(g);
        PERSONS.add(g);
        return g;
    }
    public Department add(Department d) {
        if (byDname.putIfAbsent(d.dname, d) != null)
            throw new IllegalStateException("Vi phạm key: trùng Dname " + d.dname);
        DEPARTMENTS.add(d);
        return d;
    }
    public Course add(Course c)   { COURSES.add(c); return c; }
    public Section add(Section s) { SECTIONS.add(s); return s; }
}
