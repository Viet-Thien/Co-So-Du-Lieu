package ch12.p2.hier;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Person {
    /** extent của PERSON */
    public static final List<Person> ALL_PERSONS = new ArrayList<>();

    protected String name;
    protected String ssn;
    protected LocalDate birthDate;

    public Person(String name, String ssn, LocalDate birthDate) {
        this.name = name;
        this.ssn = ssn;
        this.birthDate = birthDate;
        ALL_PERSONS.add(this);       // đối tượng mới luôn thuộc extent cha
    }

    public int age() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
    public String getName() { return name; }
}
