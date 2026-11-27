package ch12.p2;

import java.io.*;
import java.time.LocalDate;

public class PersistenceDemo {
    public static void main(String[] args) throws Exception {
        File store = new File("ALL_DEPARTMENTS.ser");  // tên bền vững

        DepartmentSet allDepartments = new DepartmentSet();
        Department d1 = new Department("Research", 5);
        Department d3 = new Department("Temp", 9);     // chỉ nằm trong biến
        Employee e1 = new Employee("John", "Wong", "333445555",
                                   LocalDate.of(1965, 12, 8));
        d1.assignEmp(e1);
        allDepartments.addDept(d1); // d1, e1 "đến được" từ ALL_DEPARTMENTS

        try (ObjectOutputStream out =
                 new ObjectOutputStream(new FileOutputStream(store))) {
            out.writeObject(allDepartments);       // lưu cả đồ thị đối tượng
        }

        DepartmentSet loaded;                     // giả lập chạy lần sau
        try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream(store))) {
            loaded = (DepartmentSet) in.readObject();
        }
        System.out.println("Số phòng ban đọc lại: " + loaded.size());
        for (Department d : loaded)
            System.out.println(d.getDname() + " có " + d.noOfEmps()
                    + " nhân viên, nhân viên đầu: "
                    + d.getEmployees().iterator().next().getLname());
        System.out.println("d3 (chưa thêm vào tập) được lưu? "
                + loaded.stream()
                        .anyMatch(d -> d.getDname().equals("Temp")));
        store.delete();
    }
}
