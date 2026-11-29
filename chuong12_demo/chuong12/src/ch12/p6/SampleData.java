package ch12.p6;

import ch12.p4.uni.*;
import ch12.p4.uni.Grade.GradeValues;
import ch12.p4.uni.Person.Gender;
import ch12.p4.uni.Person.PName;
import ch12.p4.uni.Section.Quarter;
import java.time.LocalDate;

/** Dữ liệu mẫu nhỏ cho lược đồ UNIVERSITY. */
public class SampleData {
    public static UniversityDb build() {
        UniversityDb u = new UniversityDb();
        u.db.open("UNIVERSITY");

        Department cs = u.add(new Department("Computer Science", "Engineering"));
        Department ee = u.add(new Department("Electrical Engineering", "Engineering"));
        Department math = u.add(new Department("Mathematics", "Science"));
        Department phys = u.add(new Department("Physics", "Science"));
        u.db.bind(cs, "CS_DEPARTMENT");          // tên bền vững

        Faculty smith = fac(u, cs, "Smith", "Professor", 95000);
        Faculty jones = fac(u, cs, "Jones", "Associate Professor", 82000);
        Faculty lee   = fac(u, cs, "Lee", "Professor", 99000);
        Faculty kim   = fac(u, math, "Kim", "Assistant Professor", 70000);
        cs.chair = smith;

        Course db1 = u.add(new Course("Database Systems I", "CS5120", cs));
        Course alg = u.add(new Course("Algorithms", "CS5200", cs));
        Section sDb = u.add(new Section(1, "2025", Quarter.Fall, db1));
        Section sAlg = u.add(new Section(1, "2026", Quarter.Spring, alg));

        Student an = stu(u, "Anh", "Nguyen", "senior", cs, math);
        Student binh = stu(u, "Binh", "Tran", "senior", cs, null);
        Student chi = stu(u, "Chi", "Le", "junior", math, cs);
        Student dung = stu(u, "Dung", "Pham", "senior", phys, null);
        Student jeremy = stu(u, "Jeremy", "Brown", "junior", phys, cs);
        Student em = stu(u, "Em", "Hoang", "senior", math, null);
        u.db.bind(jeremy, "JEREMY");

        GradStudent g1 = grad(u, "Giang", "Vo", cs, smith);
        GradStudent g2 = grad(u, "Hai", "Do", cs, smith);
        GradStudent g3 = grad(u, "Lan", "Bui", math, kim);
        g1.degrees.add(new Degree("MIT", "BS", "2023"));
        g1.degrees.add(new Degree("HUST", "BE", "2021"));
        g2.degrees.add(new Degree("PTIT", "BE", "2024"));

        an.assignGrade(sDb, GradeValues.A);   an.assignGrade(sAlg, GradeValues.B);
        binh.assignGrade(sAlg, GradeValues.A);
        chi.assignGrade(sDb, GradeValues.B);  chi.assignGrade(sAlg, GradeValues.C);
        dung.assignGrade(sAlg, GradeValues.B);
        em.assignGrade(sAlg, GradeValues.A);
        g1.assignGrade(sDb, GradeValues.A);   g1.assignGrade(sAlg, GradeValues.A);
        g2.assignGrade(sAlg, GradeValues.B);
        return u;
    }

    private static Faculty fac(UniversityDb u, Department d, String last,
                               String rank, double salary) {
        Faculty f = new Faculty(new PName("X", "", last), "F-" + last,
                LocalDate.of(1970, 1, 1), Gender.M, rank, salary);
        d.addFaculty(f);
        return u.add(f);
    }

    private static Student stu(UniversityDb u, String first, String last,
                               String cls, Department major, Department minor) {
        Student s = new Student(new PName(first, "", last), "S-" + last,
                LocalDate.of(2003, 1, 1), Gender.F, cls);
        s.changeMajor(major);
        s.minorsIn = minor;
        return u.add(s);
    }

    private static GradStudent grad(UniversityDb u, String first, String last,
                                    Department major, Faculty advisor) {
        GradStudent g = new GradStudent(new PName(first, "", last), "G-" + last,
                LocalDate.of(2000, 1, 1), Gender.M);
        g.changeMajor(major);
        g.assignAdvisor(advisor);
        return u.add(g);
    }
}
