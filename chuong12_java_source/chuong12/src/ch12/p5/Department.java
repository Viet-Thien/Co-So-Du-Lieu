package ch12.p5;

import java.util.*;

public class Department {
    private short dnumber;
    private String dname;
    private Set<String> locations = new HashSet<>();      // đa trị → set
    private Set<Employee> hasEmployees = new HashSet<>(); // inverse

    public Department(int dnumber, String dname) {
        this.dnumber = (short) dnumber;
        this.dname = dname;
    }

    public String dname()               { return dname; }
    public Set<String> locations()      { return locations; }
    public Set<Employee> hasEmployees() { return hasEmployees; }
}
