package ch12.p6;

import ch12.p4.uni.*;

/** Ba cách viết biến lặp D của OQL, tương đương trong Java. */
class IteratorForms {
    void demo(java.util.List<Department> departments) {
        for (Department d : departments) { }          // D in DEPARTMENTS
        departments.forEach(d -> { });                // DEPARTMENTS D
        departments.stream().forEach(d -> { });       // DEPARTMENTS AS D
    }
}
