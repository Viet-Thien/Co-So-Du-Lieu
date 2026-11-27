# Cơ sở dữ liệu — Chương 12: CSDL hướng đối tượng và đối tượng–quan hệ

**Bài thuyết trình:** https://www.canva.com/design/DAHakVITZCA/hJ065BTdEKO9YHHXvohkJg/edit

## 1. Nội dung gói bài
| Tệp / thư mục | Nội dung |
|---|---|
| `N24DCCN055.pdf` | Báo cáo 92 trang: Chương 12 (12.1 → 12.6) + Phụ lục thiết kế CSDL quan hệ (ERD, chuẩn hóa, MySQL) |
| `chuong12_demo_java.zip` | Mã Java demo |
| `chuong12_java_source/` | Mã Java nguồn đã sửa (xem `README.txt` bên trong) — chạy `run.bat` để mở menu 8 mục |
| `database/mysql/` | `QuanLyNhanSu.sql` (7 bảng gốc) · `03_du_lieu_cham_cong_10_11.sql` (dữ liệu mẫu) · `04_chuan_hoa_bangluong.sql` (chuẩn hóa + view) |

## 2. Chạy demo Java (JDK 17 trở lên)
```bat
cd chuong12_java_source\chuong12
run.bat          :: Windows
sh run.sh        :: Linux / macOS
```
Menu: **1** OID và tham chiếu · **2** tính bền vững · **3** phân cấp kiểu, extent, đa hình ·
**4** mở rộng SQL (UDT, REF, UNDER) · **5** ODMG: nghịch đảo, khóa, ngoại lệ ·
**6** interface hình học · **7** UNIVERSITY + truy vấn OQL · **8** ánh xạ EER → ODL (COMPANY) ·
**A** chạy tất cả · **0** thoát.

## 3. Chạy SQL
```sql
SOURCE database/mysql/QuanLyNhanSu.sql;                -- tao CSDL + 7 bang
SOURCE database/mysql/03_du_lieu_cham_cong_10_11.sql;  -- du lieu mau
SOURCE database/mysql/04_chuan_hoa_bangluong.sql;      -- chuan hoa: KYLUONG + view
```

## 4. Kiến thức cốt lõi (Chương 12)
- **OID**: định danh duy nhất, bất biến, không dùng lại, độc lập với giá trị thuộc tính.
- **Đối tượng vs literal**: đối tượng có OID và trạng thái thay đổi được; literal chỉ là giá trị.
- **Bộ khởi tạo kiểu**: atom, struct (tuple), collection (set, bag, list, array, dictionary).
- **Đóng gói**: thao tác = chữ ký (signature) + phương thức (method); gọi qua thông điệp.
- **Bền vững**: bằng đặt tên (naming) hoặc khả năng đến được (reachability) từ đối tượng có tên.
- **Phân cấp kiểu**: kiểu con kế thừa thuộc tính/thao tác; extent con luôn là tập con extent cha.
- **Đa hình**: cùng tên thao tác, nhiều cài đặt; gắn kết sớm (biên dịch) hoặc muộn (lúc chạy).
  Đa kế thừa dễ mơ hồ tên hàm; kế thừa chọn lọc dùng mệnh đề `EXCEPT`.
- **SQL:2008 (12.2)**: UDT/`ROW`, `ARRAY`/`MULTISET`/`LIST`/`SET`, `REF` (SYSTEM GENERATED |
  DERIVED), `INSTANTIABLE`/`NOT FINAL`, `INSTANCE METHOD`, PUBLIC/PRIVATE/PROTECTED,
  `UNDER` cho kiểu và cho bảng, `REF(t) SCOPE(bảng)` cùng toán tử `->`.
- **ODMG 3.0 (12.3)**: `interface` (chỉ hành vi, ký hiệu `:`) vs `class` (trạng thái + hành vi,
  `extends`); `relationship … inverse` tự duy trì hai chiều; extent + key; factory;
  `Database` bind/lookup/unbind; ngôn ngữ ODL.
- **Thiết kế (12.4)**: 7 bước EER → ODL; quan hệ M:N có thuộc tính tách thành lớp riêng.
- **OQL (12.5)**: trực giao; biểu thức đường dẫn; `element`; hàm gộp; `for all`/`exists`;
  `group by … partition`.
- **Phụ lục**: ERD (ký hiệu Chen) → lược đồ quan hệ → 1NF/2NF/3NF → MySQL. `BANGLUONG` tách
  `KYLUONG` (bỏ phụ thuộc bộ phận và bắc cầu), tính lại `LuongThucLinh` bằng view.
