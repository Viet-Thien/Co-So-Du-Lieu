package ch12.p3;

public class CompanyType extends DbObject {
    private final String compName, location;

    public CompanyType(String compName, String location) {
        this.compName = compName;
        this.location = location;
    }
    public String compName() { return compName; }
}
