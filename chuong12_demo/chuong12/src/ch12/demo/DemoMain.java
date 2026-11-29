package ch12.demo;

import ch12.p2.*;
import java.time.LocalDate;
import java.util.Scanner;

/** Menu demo Chương 12 — mỗi mục tương ứng một mục của bài báo cáo. */
public class DemoMain {

    static void title(String t, String say, String section) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(t + "   [" + section + "]");
        System.out.println("Ý chính: " + say);
        System.out.println("==================================================");
    }

    /** 1. OID: đối tượng khác nhau dù cùng giá trị; tham chiếu giữ liên kết. */
    static void oid() {
        title("1. Định danh đối tượng (OID) và tham chiếu",
              "đối tượng được nhận diện bằng định danh, không phải bằng giá trị",
              "mục 12.1.2 — Hình 1.3, 1.4");
        Department d1 = new Department("Research", 5);
        Department d2 = new Department("Research", 5);   // cùng giá trị
        System.out.println("d1 == d2 (cùng OID)?  " + (d1 == d2));
        Employee e = new Employee("John", "Wong", "333445555",
                LocalDate.of(1965, 12, 8));
        d1.assignEmp(e);                                 // e giữ tham chiếu tới d1
        Department ref = e.getDept();
        System.out.println("e.getDept() == d1?    " + (ref == d1));
        d1.addLocation("Houston");                       // sửa d1 qua tên khác
        System.out.println("Locations của e.getDept(): "
                + e.getDept().getLocations() + "  (thấy ngay thay đổi)");
    }

    static void run(int choice) throws Exception {
        switch (choice) {
            case 1 -> oid();
            case 2 -> {
                title("2. Tính bền vững: đối tượng có tên + khả năng đến được",
                      "chỉ đối tượng đến được từ đối tượng bền vững mới được lưu",
                      "mục 12.1.4 — Hình 1.7, 1.8");
                PersistenceDemo.main(new String[0]);
            }
            case 3 -> {
                title("3. Phân cấp kiểu, extent và đa hình",
                      "extent con luôn là tập con của extent cha; area() chọn lúc chạy",
                      "mục 12.1.5–12.1.6 — Hình 1.9–1.16");
                ch12.p2.hier.HierDemo.main(new String[0]);
            }
            case 4 -> {
                title("4. Mở rộng đối tượng của SQL (UDT, REF, UNDER) — mô phỏng",
                      "chèn vào bảng con thì cũng có ở bảng cha; REF thay cho khóa ngoại",
                      "mục 12.2.1–12.2.6 — Hình 2.1–2.14");
                ch12.p3.SqlDemo.main(new String[0]);
            }
            case 5 -> {
                title("5. Mô hình ODMG: quan hệ nghịch đảo, khóa, ngoại lệ",
                      "hai chiều của quan hệ luôn nhất quán; extent kiểm tra ràng buộc khóa",
                      "mục 12.3.4–12.3.5 — Hình 2.17–2.20");
                ch12.p4.emp.EmpDemo.main(new String[0]);
            }
            case 6 -> {
                title("6. Interface hình học và đa hình (kế thừa \":\" của ODL)",
                      "kế thừa interface chỉ kế thừa thao tác, mỗi lớp con tự cài đặt area()",
                      "mục 12.3.6 — Hình 2.34–2.37");
                ch12.p4.geo.GeoDemo.main(new String[0]);
            }
            case 7 -> {
                title("7. Lược đồ UNIVERSITY và các truy vấn OQL (viết bằng Java)",
                      "đi theo đường dẫn giữa các đối tượng, group by/partition, lượng từ",
                      "mục 12.3.6 + 12.5 — Hình 2.24–2.33, 3.1–3.15");
                ch12.p6.Queries.main(new String[0]);
            }
            case 8 -> {
                title("8. Ánh xạ EER sang ODL: lược đồ COMPANY",
                      "thuộc tính ghép/đa trị biểu diễn trực tiếp; M:N có thuộc tính thành lớp",
                      "mục 12.4 — Hình 2.38–2.42");
                ch12.p5.CompanyDemo.main(new String[0]);
            }
            default -> System.out.println("Lựa chọn không hợp lệ.");
        }
    }

    static void menu() {
        System.out.println();
        System.out.println("===== DEMO CHƯƠNG 12: CSDL HƯỚNG ĐỐI TƯỢNG =====");
        System.out.println(" 1. OID và tham chiếu                       (12.1.2)");
        System.out.println(" 2. Tính bền vững (đặt tên + đến được)      (12.1.4)");
        System.out.println(" 3. Phân cấp kiểu, extent, đa hình          (12.1.5–12.1.6)");
        System.out.println(" 4. Mở rộng đối tượng của SQL (mô phỏng)    (12.2)");
        System.out.println(" 5. ODMG: quan hệ nghịch đảo, khóa          (12.3.4–12.3.5)");
        System.out.println(" 6. Interface hình học, đa hình             (12.3.6)");
        System.out.println(" 7. UNIVERSITY + truy vấn OQL               (12.3.6 + 12.5)");
        System.out.println(" 8. Ánh xạ EER -> ODL (COMPANY)             (12.4)");
        System.out.println(" A. Chạy tất cả      0. Thoát");
        System.out.print("Chọn: ");
    }

    public static void main(String[] args) throws Exception {
        if (args.length > 0 && args[0].equalsIgnoreCase("all")) {
            for (int i = 1; i <= 8; i++) run(i);
            return;
        }
        Scanner in = new Scanner(System.in);
        while (true) {
            menu();
            if (!in.hasNextLine()) break;
            String s = in.nextLine().trim();
            if (s.equals("0")) break;
            if (s.equalsIgnoreCase("A")) {
                for (int i = 1; i <= 8; i++) run(i);
                continue;
            }
            try {
                run(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                System.out.println("Hãy nhập số 0–8 hoặc A.");
            }
        }
        System.out.println("Kết thúc demo.");
    }
}
