package ch12.p3;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

/** CREATE TYPE PERSON_TYPE ... INSTANTIABLE NOT FINAL */
public class PersonType extends DbObject {
    private String name;                       // PRIVATE: có getter public
    private char sex;
    private LocalDate birthDate;
    private final List<UsaPhone> phones = new ArrayList<>();  // ARRAY [4]
    private UsaAddr addr;

    public PersonType(String name, char sex, LocalDate birthDate,
                      UsaAddr addr) {
        this.name = name;
        this.sex = sex;
        this.birthDate = birthDate;
        this.addr = addr;
    }

    public void addPhone(UsaPhone p) {
        if (phones.size() >= 4)
            throw new IllegalStateException("PHONES tối đa 4 phần tử");
        phones.add(p);
    }

    public int age() {                          // INSTANCE METHOD AGE()
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    public String name()           { return name; }
    public UsaAddr addr()          { return addr; }
    public List<UsaPhone> phones() { return phones; }
}
