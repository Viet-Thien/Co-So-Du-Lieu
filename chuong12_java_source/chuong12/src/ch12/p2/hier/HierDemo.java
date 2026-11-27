package ch12.p2.hier;

import java.time.LocalDate;
import java.util.List;

public class HierDemo {
    public static void main(String[] args) {
        new Person("An", "001", LocalDate.of(1990, 5, 1));
        new Employee("Binh", "002", LocalDate.of(1985, 3, 9),
                     1500, LocalDate.of(2015, 1, 1));
        new Student("Chi", "003", LocalDate.of(2003, 7, 20), "CS", 3.6);
        new Student("Dung", "004", LocalDate.of(2002, 2, 2), "Math", 3.2);

        System.out.println("PERSONS   = " + Person.ALL_PERSONS.size());
        System.out.println("EMPLOYEES = " + Employee.ALL_EMPLOYEES.size());
        System.out.println("STUDENTS  = " + Student.ALL_STUDENTS.size());
        System.out.println("STUDENTS là tập con của PERSONS? "
                + Person.ALL_PERSONS.containsAll(Student.ALL_STUDENTS));

        List<GeometryObject> shapes = List.of(
                new Rectangle(0, 0, 4, 3),
                new Triangle(1, 1, 3, 4, 90),
                new Circle(2, 2, 1.5));
        for (GeometryObject g : shapes)       // gắn kết muộn lúc chạy
            System.out.println(g);

        System.out.println("EngineeringManager.salary() = "
                + new EngineeringManager().salary());
    }
}
