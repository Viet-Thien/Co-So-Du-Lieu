package ch12.p4.emp;

import ch12.p4.odmg.InMemoryDatabase;

public class EmpDemo {
    public static void main(String[] args) throws Exception {
        CompanyDb db = new CompanyDb();
        Department research = new Department("Research", 5);
        Department admin = new Department("Administration", 4);
        db.add(research);
        db.add(admin);
        Employee e = new Employee("John Smith", "123456789", 31);
        db.add(e);

        e.setWorksFor(research);
        System.out.println("Research có " + research.hasEmps().size()
                + " nhân viên, Administration có " + admin.hasEmps().size());

        e.reassignEmp("Administration", db);   // đổi phòng ban
        System.out.println("Sau reassign_emp: Research "
                + research.hasEmps().size() + ", Administration "
                + admin.hasEmps().size());

        try {
            db.add(new Employee("Trùng khóa", "123456789", 25));
        } catch (IllegalArgumentException ex) {
            System.out.println("Vi phạm key: " + ex.getMessage());
        }
        try {
            e.reassignEmp("Sales", db);
        } catch (DnameNotValidException ex) {
            System.out.println("Ngoại lệ: " + ex.getMessage());
        }

        InMemoryDatabase odb = new InMemoryDatabase();
        odb.open("COMPANY");
        odb.bind(research, "RESEARCH_DEPARTMENT");      // tên bền vững
        System.out.println("lookup -> "
                + ((Department) odb.lookup("RESEARCH_DEPARTMENT")).dname());
    }
}
