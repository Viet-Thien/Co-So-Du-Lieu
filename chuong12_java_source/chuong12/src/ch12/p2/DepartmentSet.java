package ch12.p2;

import java.util.HashSet;

/** DEPARTMENT_SET: type set(DEPARTMENT) cùng các thao tác. */
public class DepartmentSet extends HashSet<Department> {
    private static final long serialVersionUID = 1L;

    public boolean addDept(Department d)    { return add(d); }
    public boolean removeDept(Department d) { return remove(d); }
}
