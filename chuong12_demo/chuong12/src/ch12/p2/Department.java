package ch12.p2;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/** DEPARTMENT: tuple lồng nhau và các tập hợp (set). */
public class Department implements Serializable {
    private static final long serialVersionUID = 1L;

    private String dname;
    private int dnumber;
    private Employee manager;                               // Mgr.Manager
    private LocalDate mgrStartDate;                         // Mgr.Start_date
    private final HashSet<String> locations = new HashSet<>();     // set(string)
    private final HashSet<Employee> employees = new HashSet<>();   // set(EMPLOYEE)

    public Department(String dname, int dnumber) {
        this.dname = dname;
        this.dnumber = dnumber;
    }

    public int noOfEmps() { return employees.size(); }

    /** Thêm nhân viên: gỡ khỏi phòng ban cũ để hai chiều luôn nhất quán. */
    public boolean assignEmp(Employee e) {
        Department old = e.getDept();
        if (old != null && old != this) old.removeEmp(e);
        e.setDept(this);
        return employees.add(e);
    }

    public boolean removeEmp(Employee e) {
        if (!employees.remove(e)) return false;
        e.setDept(null);
        return true;
    }

    public void setManager(Employee m, LocalDate start) {
        this.manager = m;
        this.mgrStartDate = start;
    }

    public void addLocation(String l)    { locations.add(l); }
    public String getDname()             { return dname; }
    public Set<Employee> getEmployees()  { return employees; }
    public Set<String> getLocations()    { return locations; }
}
