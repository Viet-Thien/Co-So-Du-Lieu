package ch12.p2.hier;

/** Đa kế thừa qua interface; trùng tên hàm → người dùng phải chọn. */
public class EngineeringManager implements Manager, Engineer {
    @Override
    public double salary() {
        return Manager.super.salary();   // chọn rõ hàm được kế thừa
    }
}
