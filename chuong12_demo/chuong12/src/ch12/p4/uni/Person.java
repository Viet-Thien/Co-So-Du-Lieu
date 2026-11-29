package ch12.p4.uni;

import java.time.LocalDate;
import java.time.Period;

/** class Person (extent Persons key Ssn) */
public class Person {
    public enum Gender { M, F }
    public record PName(String fname, String mname, String lname) { }
    public record Address(int no, String street, int aptNo,
                          String city, String state, int zip) { }

    public PName name;
    public String ssn;
    public LocalDate birthDate;
    public Gender sex;
    public Address address;

    public Person(PName name, String ssn, LocalDate birthDate, Gender sex) {
        this.name = name;
        this.ssn = ssn;
        this.birthDate = birthDate;
        this.sex = sex;
    }

    public int age() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}
