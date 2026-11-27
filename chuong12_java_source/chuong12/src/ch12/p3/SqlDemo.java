package ch12.p3;

import java.time.LocalDate;

public class SqlDemo {
    public static void main(String[] args) {
        // CREATE TABLE ... OF ... UNDER ...
        Table<PersonType> PERSON = new Table<>("PERSON");
        Table<EmployeeType> EMPLOYEE = new Table<>("EMPLOYEE", PERSON);
        Table<ManagerType> MANAGER = new Table<>("MANAGER", EMPLOYEE);
        Table<StudentType> STUDENT = new Table<>("STUDENT", PERSON);
        Table<CompanyType> COMPANY = new Table<>("COMPANY");
        Table<EmploymentType> EMPLOYMENT = new Table<>("EMPLOYMENT");

        UsaAddr addr = new UsaAddr(
                new StreetAddr("12", "Main St", null, null),
                "Houston", "77001");
        ManagerType m = new ManagerType("Nguyen An", 'M',
                LocalDate.of(1980, 4, 2), addr, "MGR1", 2500, "123-45-6789",
                "Research");
        m.addPhone(new UsaPhone("work", "713", "5551234"));
        MANAGER.insert(m);                 // tự chèn vào EMPLOYEE và PERSON
        STUDENT.insert(new StudentType("Tran Binh", 'M',
                LocalDate.of(2003, 9, 1), addr, "CS", "S001", "BS"));

        System.out.println("MANAGER=" + MANAGER.size()
                + "  EMPLOYEE=" + EMPLOYEE.size()
                + "  STUDENT=" + STUDENT.size()
                + "  PERSON=" + PERSON.size());

        CompanyType abc = new CompanyType("ABCXYZ", "Houston");
        COMPANY.insert(abc);
        EMPLOYMENT.insert(new EmploymentType(EMPLOYEE.ref(m),
                COMPANY.ref(abc)));

        // SELECT E.Employee->NAME FROM EMPLOYMENT AS E
        // WHERE  E.Company->COMP_NAME = 'ABCXYZ'
        EMPLOYMENT.stream()
                .filter(e -> e.company().deref().compName().equals("ABCXYZ"))
                .map(e -> e.employee().deref().name())
                .forEach(n -> System.out.println(
                        "Nhân viên của ABCXYZ: " + n));

        System.out.println("PHONES[1]  = " + m.phones().get(0).phoneNum());
        System.out.println("ADDR.CITY  = " + m.addr().city());
        System.out.println("CARDINALITY(PHONES) = " + m.phones().size());
        System.out.println("AGE()      = " + m.age());
    }
}
