package ch12.p4.uni;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/** class Faculty extends Person (extent Faculty) */
public class Faculty extends Person {
    public String rank;
    public double salary;
    public String office, phone;
    public Department worksIn;                                   // 1
    public Set<GradStudent> advises = new HashSet<>();           // N
    public Set<GradStudent> onCommitteeOf = new HashSet<>();     // M:N

    public Faculty(PName name, String ssn, LocalDate birth, Gender sex,
                   String rank, double salary) {
        super(name, ssn, birth, sex);
        this.rank = rank;
        this.salary = salary;
    }

    public void giveRaise(double raise) { salary += raise; }
    public void promote(String newRank) { rank = newRank; }

    /** Advises ↔ Advisor: gỡ khỏi giảng viên hướng dẫn cũ rồi mới gán mới. */
    public void advise(GradStudent g) {
        Faculty old = g.advisor;
        if (old != null && old != this) old.advises.remove(g);
        advises.add(g);
        g.advisor = this;
    }

    /** Committee ↔ On_committee_of: quan hệ M:N nên chỉ cần thêm cả hai phía. */
    public void joinCommittee(GradStudent g) {
        onCommitteeOf.add(g);
        g.committee.add(this);
    }

    public void leaveCommittee(GradStudent g) {
        onCommitteeOf.remove(g);
        g.committee.remove(this);
    }
}
