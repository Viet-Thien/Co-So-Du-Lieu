package ch12.p3;

/** UDT không INSTANTIABLE: STREET_ADDR_TYPE (chỉ làm kiểu thuộc tính). */
record StreetAddr(String number, String streetName,
                  String aptNo, String suiteNo) { }
