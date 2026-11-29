package ch12.p4.uni;

import java.util.HashSet;
import java.util.Set;

/** class Section (extent Sections) */
public class Section {
    public enum Quarter { Fall, Winter, Spring, Summer }

    public int secNo;
    public String year;
    public Quarter qtr;
    public Set<Grade> students = new HashSet<>();   // set<Grade>
    public Course ofCourse;

    public Section(int secNo, String year, Quarter qtr, Course ofCourse) {
        this.secNo = secNo;
        this.year = year;
        this.qtr = qtr;
        this.ofCourse = ofCourse;
        ofCourse.hasSections.add(this);          // inverse: Has_sections
    }
}
