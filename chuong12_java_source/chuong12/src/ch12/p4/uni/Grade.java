package ch12.p4.uni;

/** Lớp biểu diễn quan hệ M:N STUDENT – SECTION có thuộc tính Grade. */
public class Grade {
    public enum GradeValues {
        A(4), B(3), C(2), D(1), F(0), I(-1), P(-1);
        public final int points;            // I, P không tính vào GPA
        GradeValues(int points) { this.points = points; }
    }

    public GradeValues grade;
    public Section section;
    public Student student;

    public Grade(GradeValues grade, Section section, Student student) {
        this.grade = grade;
        this.section = section;
        this.student = student;
        section.students.add(this);          // inverse: Section::Students
        student.completedSections.add(this); // inverse: Completed_sections
    }
}
