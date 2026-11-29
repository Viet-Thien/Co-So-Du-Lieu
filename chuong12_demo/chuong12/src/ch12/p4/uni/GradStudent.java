package ch12.p4.uni;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/** class Grad_Student extends Student (extent Grad_Students) */
public class GradStudent extends Student {
    public Set<Degree> degrees = new HashSet<>();
    public Faculty advisor;
    public Set<Faculty> committee = new HashSet<>();

    public GradStudent(PName name, String ssn, LocalDate birth, Gender sex) {
        super(name, ssn, birth, sex, "graduate");
    }

    public void assignAdvisor(Faculty f)         { f.advise(this); }
    public void assignCommitteeMember(Faculty f) { f.joinCommittee(this); }
}
