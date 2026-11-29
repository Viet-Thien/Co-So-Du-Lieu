package ch12.p2;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;

/** EMPLOYEE: kiểu tuple, thuộc tính tham chiếu = OID của đối tượng khác. */
public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private String fname;
    private String lname;
    private String ssn;
    private LocalDate birthDate;
    private double salary;
    private Employee supervisor;   // Supervisor: EMPLOYEE
    private Department dept;       // Dept: DEPARTMENT

    public Employee(String fname, String lname, String ssn,
                    LocalDate birthDate) {
        this.fname = fname;
        this.lname = lname;
        this.ssn = ssn;
        this.birthDate = birthDate;
    }

    public int age() {                         // operation age: integer
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    public String getLname()              { return lname; }
    public Department getDept()           { return dept; }
    void setDept(Department dept)         { this.dept = dept; }
    public void setSupervisor(Employee s) { this.supervisor = s; }
    public Employee getSupervisor()       { return supervisor; }
    public void setSalary(double salary)  { this.salary = salary; }
}
