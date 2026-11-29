package ch12.p4.emp;

import java.time.LocalDate;
import java.util.*;

/** class DEPARTMENT (extent ALL_DEPARTMENTS key Dname, Dnumber) */
public class Department {
    public record DeptMgr(Employee manager, LocalDate startDate) { }
    public record Proj(String projName, double weeklyHours) { }

    private String dname;
    private short dnumber;
    private DeptMgr mgr;                                  // struct
    private Set<String> locations = new HashSet<>();      // set<string>
    private List<Proj> projs = new ArrayList<>();         // struct Projs
    private Set<Employee> hasEmps = new HashSet<>();      // set<EMPLOYEE>

    public Department(String dname, int dnumber) {
        this.dname = dname;
        this.dnumber = (short) dnumber;
    }

    public void changeManager(Employee m, LocalDate start) {
        this.mgr = new DeptMgr(m, start);
    }

    public String dname()            { return dname; }
    public int dnumber()             { return dnumber; }
    public Set<Employee> hasEmps()   { return hasEmps; }
    public Set<String> locations()   { return locations; }
}
