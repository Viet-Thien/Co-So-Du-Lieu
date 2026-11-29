package ch12.p5;

import java.util.ArrayList;
import java.util.List;

/** Bước 1 + 5: thuộc tính ghép → record, thực thể yếu → list<struct>. */
public class Employee {
    public record Ename(String fname, String lname) { }
    public record Dependent(String depName, String relationship) { }

    private String ssn;
    private Ename name;                               // composite
    private double salary;
    private String address;
    private List<Dependent> dependents = new ArrayList<>();   // DEPENDENT
    private Department worksFor;                      // Bước 2: WORKS_FOR
    private List<WorksOn> projects = new ArrayList<>();       // Bước 7

    public Employee(String ssn, Ename name, double salary, String address) {
        this.ssn = ssn;
        this.name = name;
        this.salary = salary;
        this.address = address;
    }

    public double annualSalary() { return salary * 12; }       // Bước 3

    public WorksOn assignTo(Project p, double hours) {
        return new WorksOn(this, p, hours);   // tạo lớp quan hệ, hai chiều
    }

    public void addDependent(Dependent d) { dependents.add(d); }
    public void setWorksFor(Department d) {
        worksFor = d;
        d.hasEmployees().add(this);
    }

    public String ssn()                 { return ssn; }
    public Ename name()                 { return name; }
    public List<Dependent> dependents() { return dependents; }
    public List<WorksOn> projects()     { return projects; }
}
