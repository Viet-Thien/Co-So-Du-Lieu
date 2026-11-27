-- 04_chuan_hoa_bangluong.sql
-- Chuan hoa BANGLUONG theo muc 4.4 va muc 6.2 cua bao cao:
--   * NgayCongChuan phu thuoc (Thang, Nam)  -> tach bang KYLUONG
--   * LuongThucLinh = LuongCong - TienPhat  -> bo cot du thua, tinh lai bang view
-- Chay SAU QuanLyNhanSu.sql.

USE QuanLyNhanSu;

-- 1. Bang ky luong: ngay cong chuan phu thuoc (Thang, Nam)
CREATE TABLE KYLUONG (
    Thang         INT NOT NULL,
    Nam           INT NOT NULL,
    NgayCongChuan INT NOT NULL,
    PRIMARY KEY (Thang, Nam)
);

-- 2. Chuyen du lieu cu sang KYLUONG
INSERT INTO KYLUONG (Thang, Nam, NgayCongChuan)
SELECT DISTINCT Thang, Nam, NgayCongChuan FROM BANGLUONG;

-- 3. Noi BANGLUONG voi KYLUONG
ALTER TABLE BANGLUONG
    ADD CONSTRAINT FK_BL_KYLUONG
    FOREIGN KEY (Thang, Nam) REFERENCES KYLUONG(Thang, Nam);

-- 4. Bo cot du thua
ALTER TABLE BANGLUONG
    DROP COLUMN NgayCongChuan,
    DROP COLUMN LuongThucLinh;

-- 5. View cho bao cao: tinh lai cac cot da bo
CREATE VIEW V_BANGLUONG AS
SELECT bl.*, kl.NgayCongChuan,
       (bl.LuongCong - bl.TienPhat) AS LuongThucLinh
FROM BANGLUONG bl
JOIN KYLUONG kl ON kl.Thang = bl.Thang AND kl.Nam = bl.Nam;
