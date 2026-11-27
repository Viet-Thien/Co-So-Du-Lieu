import org.odmg.*;                       // ODMG 3.0 Java binding (minh họa)

public class OdmgJavaBinding {
    public static void main(String[] args) throws Exception {
        Implementation odmg = /* do nhà cung cấp ODBMS cấp */ null;
        Database db = odmg.newDatabase();
        db.open("DB1", Database.OPEN_READ_WRITE);        // mở CSDL

        Transaction tx = odmg.newTransaction();
        tx.begin();                                       // bắt đầu giao dịch
        Student s = new Student("John Smith");           // lớp Java thường
        db.bind(s, "John_Smith");            // đặt tên bền vững cho s

        OQLQuery q = odmg.newOQLQuery();                 // truy vấn OQL
        q.create("select d.Dname from d in Departments "
               + "where d.College = 'Engineering'");
        DBag result = (DBag) q.execute();
        for (Object o : result) System.out.println(o);

        tx.commit();                                      // lưu thay đổi
        db.close();
    }
}
