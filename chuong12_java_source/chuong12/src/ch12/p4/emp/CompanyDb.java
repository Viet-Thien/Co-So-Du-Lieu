package ch12.p4.emp;

import java.util.ArrayList;
import java.util.List;

/** Chứa extent và kiểm tra ràng buộc khóa (key). */
public class CompanyDb {
    public final List<Employee> ALL_EMPLOYEES = new ArrayList<>();
    public final List<Department> ALL_DEPARTMENTS = new ArrayList<>();

    public void add(Employee e) {
        if (ALL_EMPLOYEES.stream().anyMatch(x -> x.ssn().equals(e.ssn())))
            throw new IllegalArgumentException("Trùng khóa Ssn: " + e.ssn());
        ALL_EMPLOYEES.add(e);
    }

    public void add(Department d) {
        boolean dup = ALL_DEPARTMENTS.stream().anyMatch(x ->
                x.dname().equals(d.dname()) || x.dnumber() == d.dnumber());
        if (dup)
            throw new IllegalArgumentException("Trùng khóa Dname/Dnumber");
        ALL_DEPARTMENTS.add(d);
    }

    public Department findDepartment(String dname) {
        return ALL_DEPARTMENTS.stream()
                .filter(d -> d.dname().equals(dname))
                .findFirst().orElse(null);
    }
}
