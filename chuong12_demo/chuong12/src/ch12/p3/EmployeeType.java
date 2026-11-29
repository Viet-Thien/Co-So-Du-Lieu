package ch12.p3;

import java.time.LocalDate;

/** CREATE TYPE EMPLOYEE_TYPE UNDER PERSON_TYPE */
public class EmployeeType extends PersonType {
    private String jobCode;
    private double salary;
    private String ssn;

    public EmployeeType(String name, char sex, LocalDate birth, UsaAddr addr,
                        String jobCode, double salary, String ssn) {
        super(name, sex, birth, addr);
        this.jobCode = jobCode;
        this.salary = salary;
        this.ssn = ssn;
    }

    public double salary() { return salary; }
}
