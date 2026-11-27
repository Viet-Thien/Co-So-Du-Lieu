MÃ JAVA DEMO — BÁO CÁO CHƯƠNG 12
Cơ sở dữ liệu hướng đối tượng và đối tượng–quan hệ (JDK 17+, đã chạy thử JDK 21 và 26)

1. CHẠY NHANH
   Windows: run.bat        Linux/macOS: sh run.sh
   VS Code: chạy lớp ch12.demo.DemoMain
   Chạy hết không cần menu: java -cp out ch12.demo.DemoMain all
   PowerShell (biên dịch + chạy 7 lớp demo): ./build.ps1

2. MENU DEMO ↔ MỤC TRONG BÁO CÁO
   1  OID và tham chiếu             mục 12.1.2 — Hình 1.3, 1.4
   2  Tính bền vững                 mục 12.1.4 — Hình 1.7, 1.8
   3  Phân cấp kiểu, extent         mục 12.1.5–12.1.6 — Hình 1.9–1.16
   4  Mở rộng SQL (UDT, REF, UNDER) mục 12.2 — Hình 2.1–2.14
   5  ODMG: nghịch đảo, khóa        mục 12.3.4–12.3.5 — Hình 2.17–2.20
   6  Interface hình học            mục 12.3.6 — Hình 2.34–2.37
   7  UNIVERSITY + truy vấn OQL     mục 12.3.6 + 12.5 — Hình 2.24–2.33, 3.1–3.15
   8  Ánh xạ EER → ODL (COMPANY)    mục 12.4 — Hình 2.38–2.42

3. KIẾN THỨC TÓM TẮT (Chương 12)
   - OID: định danh duy nhất, bất biến, không dùng lại, độc lập với giá trị thuộc tính.
   - Đối tượng ≠ literal: đối tượng có OID và trạng thái thay đổi được; literal chỉ là giá trị.
   - Bộ khởi tạo kiểu: atom, struct (tuple), collection (set, bag, list, array, dictionary).
   - Đóng gói: thao tác = chữ ký (signature) + phương thức (method); gọi bằng thông điệp.
   - Bền vững: bằng đặt tên (naming) hoặc khả năng đến được (reachability) từ đối tượng có tên.
   - Phân cấp kiểu: kiểu con kế thừa thuộc tính/thao tác; extent con luôn là tập con extent cha.
   - Đa hình: cùng tên thao tác, nhiều cài đặt; gắn kết sớm (biên dịch) hay muộn (lúc chạy).
   - Đa kế thừa dễ mơ hồ tên hàm; kế thừa chọn lọc dùng mệnh đề EXCEPT.
   - SQL:2008 (12.2): UDT/ROW TYPE, ARRAY/MULTISET/LIST/SET, REF (SYSTEM GENERATED | DERIVED),
     INSTANTIABLE/NOT FINAL, INSTANCE METHOD, PUBLIC/PRIVATE/PROTECTED, UNDER cho kiểu và bảng,
     REF(t) SCOPE(bảng) cùng toán tử giải tham chiếu ->.
   - ODMG 3.0 (12.3): interface (chỉ hành vi, ký hiệu ":") vs class (trạng thái + hành vi, extends);
     relationship … inverse tự duy trì hai chiều; extent + key; factory; Database bind/lookup/unbind; ODL.
   - Thiết kế (12.4): 7 bước EER → ODL; quan hệ M:N có thuộc tính tách thành lớp riêng.
   - OQL (12.5): trực giao, biểu thức đường dẫn, element, hàm gộp, for all/exists, group by … partition.

4. CẤU TRÚC MÃ
   src/ch12/p2 (12.1) · p3 (12.2) · p4/{uni,geo,odmg,emp} (12.3) · p5 (12.4) · p6 (12.5) · demo
   illustr/OdmgJavaBinding.java: chỉ minh họa API org.odmg, cần ODBMS thật mới chạy.
