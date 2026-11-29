package ch12.p3;

import java.time.LocalDate;

/** CREATE TYPE MANAGER_TYPE UNDER EMPLOYEE_TYPE */
public class ManagerType extends EmployeeType {
    private String deptManaged;

    public ManagerType(String name, char sex, LocalDate birth, UsaAddr addr,
                       String jobCode, double salary, String ssn,
                       String deptManaged) {
        super(name, sex, birth, addr, jobCode, salary, ssn);
        this.deptManaged = deptManaged;
    }

    public String deptManaged() { return deptManaged; }
}
