package ch12.p4.uni;

import java.util.HashSet;
import java.util.Set;

/** class Course (extent Courses key Cno) */
public class Course {
    public String cname, cno, description;
    public Set<Section> hasSections = new HashSet<>();
    public Department offeredBy;

    public Course(String cname, String cno, Department offeredBy) {
        this.cname = cname;
        this.cno = cno;
        this.offeredBy = offeredBy;
        offeredBy.offers.add(this);              // inverse: Offers
    }
}
