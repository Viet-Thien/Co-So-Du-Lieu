package ch12.p3;

/** EMPLOYMENT_TYPE: hai thuộc tính REF với SCOPE riêng. */
public class EmploymentType extends DbObject {
    // REF (EMPLOYEE_TYPE) SCOPE (EMPLOYEE)
    private final Ref<EmployeeType> employee;
    // REF (COMPANY_TYPE) SCOPE (COMPANY)
    private final Ref<CompanyType> company;

    public EmploymentType(Ref<EmployeeType> employee,
                          Ref<CompanyType> company) {
        this.employee = employee;
        this.company = company;
    }
    public Ref<EmployeeType> employee() { return employee; }
    public Ref<CompanyType> company()   { return company; }
}
