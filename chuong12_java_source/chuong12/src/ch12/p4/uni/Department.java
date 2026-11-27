package ch12.p4.uni;

import java.util.HashSet;
import java.util.Set;

/** class Department (extent Departments key Dname) */
public class Department {
    public String dname, dphone, doffice, college;
    public Faculty chair;
    public Set<Faculty> hasFaculty = new HashSet<>();
    public Set<Student> hasMajors = new HashSet<>();
    public Set<Course> offers = new HashSet<>();

    public Department(String dname, String college) {
        this.dname = dname;
        this.college = college;
    }

    /** Has_faculty ↔ Works_in: gỡ giảng viên khỏi khoa cũ trước khi gán khoa mới. */
    public void addFaculty(Faculty f) {
        Department old = f.worksIn;
        if (old != null && old != this) old.hasFaculty.remove(f);
        hasFaculty.add(f);
        f.worksIn = this;
    }
}
