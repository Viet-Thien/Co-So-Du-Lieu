package ch12.p4.odmg;

/** interface Database của ODMG: mở, đóng và đặt tên bền vững cho đối tượng. */
public interface Database {
    int OPEN_READ_ONLY  = 1;
    int OPEN_READ_WRITE = 2;
    int OPEN_EXISTING   = 3;

    void open(String databaseName, int openMode);
    void close();
    void bind(Object someObject, String name);   // đặt tên cho đối tượng
    Object unbind(String name);
    Object lookup(String objectName);            // tìm theo tên

    /** Dạng rút gọn dùng trong các ví dụ: mặc định mở để đọc/ghi. */
    default void open(String databaseName) {
        open(databaseName, OPEN_READ_WRITE);
    }
}
