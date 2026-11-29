package ch12.p4.emp;

/** class EMPLOYEE (extent ALL_EMPLOYEES key Ssn) */
public class Employee {
    private String name;
    private String ssn;
    private short age;
    private Department worksFor;      // relationship ... inverse Has_emps

    public Employee(String name, String ssn, int age) {
        this.name = name;
        this.ssn = ssn;
        this.age = (short) age;
    }

    /** Gán quan hệ và tự duy trì chiều nghịch đảo Has_emps. */
    public void setWorksFor(Department d) {
        if (worksFor != null) worksFor.hasEmps().remove(this);
        worksFor = d;
        if (d != null) d.hasEmps().add(this);
    }

    public void reassignEmp(String newDname, CompanyDb db)
            throws DnameNotValidException {
        Department d = db.findDepartment(newDname);
        if (d == null) throw new DnameNotValidException(newDname);
        setWorksFor(d);
    }

    public String name()           { return name; }
    public String ssn()            { return ssn; }
    public Department worksFor()   { return worksFor; }
}
