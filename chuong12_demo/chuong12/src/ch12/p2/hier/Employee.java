package ch12.p2.hier;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** EMPLOYEE subtype-of PERSON */
public class Employee extends Person {
    public static final List<Employee> ALL_EMPLOYEES = new ArrayList<>();

    protected double salary;
    protected LocalDate hireDate;

    public Employee(String name, String ssn, LocalDate birth,
                    double salary, LocalDate hireDate) {
        super(name, ssn, birth);     // tự thêm vào ALL_PERSONS
        this.salary = salary;
        this.hireDate = hireDate;
        ALL_EMPLOYEES.add(this);
    }

    public double salary() { return salary; }
    public int seniority() {
        return LocalDate.now().getYear() - hireDate.getYear();
    }
}
