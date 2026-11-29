package ch12.p6;

import ch12.p4.uni.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.*;

/** Các truy vấn OQL Q0 - Q17 viết bằng Java Stream. */
public class Queries {
    final UniversityDb u = SampleData.build();
    final Department cs = (Department) u.db.lookup("CS_DEPARTMENT");

    static String full(Person p) {
        return p.name.fname() + " " + p.name.lname();
    }
    static void show(String q, Object result) {
        System.out.println(q + ": " + result);
    }

    void q0() {
        // select D.Dname from D in DEPARTMENTS
        // where  D.College = 'Engineering'
        List<String> r = u.DEPARTMENTS.stream()
                .filter(d -> d.college.equals("Engineering"))
                .map(d -> d.dname)
                .collect(toList());                    // bag<string>
        show("Q0", r);
    }

    void q1() {
        show("Q1 (số DEPARTMENT)", u.DEPARTMENTS.size());
        show("Q1A", cs.dname);                         // CS_DEPARTMENT
    }

    void q2() {
        show("Q2", full(cs.chair));                    // .Chair
        show("Q2A", cs.chair.rank);                    // .Chair.Rank
        show("Q2B", cs.hasFaculty.stream()
                .map(f -> f.name.lname()).sorted().toList());
    }

    void q3() {
        List<String> a = cs.hasFaculty.stream()        // Q3A: bag
                .map(f -> f.rank).sorted().collect(toList());
        Set<String> b = cs.hasFaculty.stream()         // Q3B: distinct
                .map(f -> f.rank)
                .collect(toCollection(TreeSet::new));
        show("Q3A", a);
        show("Q3B", b);
    }

    record Name(String lastName, String firstName) { }
    record Deg(String deg, String yr, String college) { }
    record Q4A(Name name, List<Deg> degrees) { }

    void q4() {
        show("Q4", cs.chair.advises.stream()
                .map(Queries::full).sorted().toList());
        cs.chair.advises.stream()
                .sorted(Comparator.comparing(s -> s.name.lname()))
                .map(s -> new Q4A(
                        new Name(s.name.lname(), s.name.fname()),
                        s.degrees.stream()
                                .map(d -> new Deg(d.degree(), d.year(),
                                                  d.college()))
                                .sorted(Comparator.comparing(Deg::yr))
                                .toList()))
                .forEach(x -> show("Q4A", x));
    }

    record Row(String lastName, String firstName, double gpa) { }

    List<Row> seniorsOf(Stream<Student> in) {
        return in.filter(s -> s.className.equals("senior"))
                .map(s -> new Row(s.name.lname(), s.name.fname(), s.gpa()))
                .sorted(Comparator.comparingDouble(Row::gpa).reversed()
                        .thenComparing(Row::lastName)
                        .thenComparing(Row::firstName))
                .toList();
    }

    void q5() {
        show("Q5A", seniorsOf(cs.hasMajors.stream()));
        show("Q5B", seniorsOf(u.STUDENTS.stream()
                .filter(s -> s.majorsIn.dname
                        .equals("Computer Science"))));
    }

    /** View: define Has_minors(Dept_name) as select S from S in STUDENTS */
    List<Student> hasMinors(String deptName) {
        return u.STUDENTS.stream()
                .filter(s -> s.minorsIn != null
                        && s.minorsIn.dname.equals(deptName))
                .toList();
    }

    static <T> T element(Stream<T> s) {                // toán tử element
        List<T> l = s.toList();
        if (l.size() != 1)
            throw new IllegalStateException("element: " + l.size());
        return l.get(0);
    }

    void q6to9() {
        show("V1 Has_minors('Computer Science')",
                hasMinors("Computer Science").stream()
                        .map(Queries::full).toList());
        show("Q6", element(u.DEPARTMENTS.stream()
                .filter(d -> d.dname.equals("Computer Science"))).dname);
        show("Q7", hasMinors("Computer Science").size());      // count
        show("Q8", u.STUDENTS.stream()
                .filter(s -> s.majorsIn.dname.equals("Computer Science")
                          && s.className.equals("senior"))
                .mapToDouble(Student::gpa).average().orElse(0)); // avg
        int nguong = 1;     // sách dùng 100; dữ liệu mẫu nhỏ nên dùng 1
        show("Q9", u.DEPARTMENTS.stream()
                .filter(d -> d.hasMajors.size() > nguong)
                .map(d -> d.dname).toList());
    }

    void q10to13() {
        show("Q10", u.STUDENTS.stream()
                .filter(s -> s.completedSections.stream().anyMatch(c ->
                        c.section.ofCourse.cname
                                .equals("Database Systems I")))
                .map(s -> s.name.lname() + ", " + s.name.fname())
                .sorted().toList());
        Student jeremy = (Student) u.db.lookup("JEREMY");
        show("Q11", hasMinors("Computer Science").contains(jeremy)); // in
        List<GradStudent> csGrads = u.GRAD_STUDENTS.stream()
                .filter(s -> s.majorsIn.dname.equals("Computer Science"))
                .toList();
        show("Q12", csGrads.stream()                              // for all
                .allMatch(g -> cs.hasFaculty.contains(g.advisor)));
        show("Q13", csGrads.stream()                              // exists
                .anyMatch(g -> g.gpa() == 4.0));
    }

    void q14to15() {
        show("Q14", u.FACULTY.stream()                 // first(... desc)
                .max(Comparator.comparingDouble(f -> f.salary))
                .map(f -> f.name.lname() + " " + f.salary).get());
        show("Q15", cs.hasMajors.stream()
                .sorted(Comparator.comparingDouble(Student::gpa)
                        .reversed()
                        .thenComparing(s -> s.name.lname())
                        .thenComparing(s -> s.name.fname()))
                .limit(3)                              // [0:2]
                .map(s -> s.name.lname() + " " + s.gpa()).toList());
    }

    void q16to17() {
        // group by dept_name: S.Majors_in.Dname (partition = danh sách)
        Map<String, List<Student>> partition = u.STUDENTS.stream()
                .collect(groupingBy(s -> s.majorsIn.dname,
                                    TreeMap::new, toList()));
        partition.forEach((dept, p) -> show("Q16",
                "dept_name=" + dept + ", number_of_majors=" + p.size()));
        partition.entrySet().stream()
                .filter(e -> e.getValue().size() > 1)  // having
                .forEach(e -> show("Q17", "dept_name=" + e.getKey()
                        + ", avg_gpa=" + String.format(java.util.Locale.US, "%.2f",
                        e.getValue().stream().mapToDouble(Student::gpa)
                                .average().orElse(0))));
    }

    public static void main(String[] args) {
        Queries q = new Queries();
        q.q0(); q.q1(); q.q2(); q.q3(); q.q4(); q.q5();
        q.q6to9(); q.q10to13(); q.q14to15(); q.q16to17();
    }
}
