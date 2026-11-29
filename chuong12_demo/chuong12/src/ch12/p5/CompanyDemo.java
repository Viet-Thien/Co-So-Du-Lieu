package ch12.p5;

import ch12.p5.Employee.Dependent;
import ch12.p5.Employee.Ename;

public class CompanyDemo {
    public static void main(String[] args) {
        Department research = new Department(5, "Research");
        research.locations().add("Houston");
        research.locations().add("Stafford");
        Project px = new Project(1, "ProductX");

        Employee e = new Employee("333445555", new Ename("John", "Wong"),
                                  4000, "638 Voss, Houston, TX");
        e.setWorksFor(research);
        e.addDependent(new Dependent("Alice", "Daughter"));
        e.assignTo(px, 32.5);

        System.out.println(e.name().fname() + " " + e.name().lname()
                + ": lương năm = " + e.annualSalary());
        System.out.println("Người phụ thuộc: " + e.dependents());
        System.out.println("Research có " + research.hasEmployees().size()
                + " nhân viên, địa điểm " + research.locations());
        e.projects().forEach(w -> System.out.println(
                w.project().pname() + ": " + w.hours() + " giờ/tuần"));
        System.out.println("ProductX có " + px.workers().size()
                + " người tham gia");
    }
}
