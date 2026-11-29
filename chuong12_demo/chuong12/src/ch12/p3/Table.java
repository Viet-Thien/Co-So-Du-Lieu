package ch12.p3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;

/** CREATE TABLE ... OF kiểu [UNDER bảng_cha] */
public class Table<T extends DbObject> {
    private final String name;
    private final Table<?> parent;                    // UNDER
    private final Map<Long, T> rows = new LinkedHashMap<>();

    public Table(String name)               { this(name, null); }
    public Table(String name, Table<?> parent) {
        this.name = name;
        this.parent = parent;
    }

    public void insert(T row) { insertUp(row); }

    @SuppressWarnings("unchecked")
    private void insertUp(DbObject row) {
        rows.put(row.oid(), (T) row);
        if (parent != null) parent.insertUp(row);   // bộ cũng nằm ở bảng cha
    }

    public T byOid(long oid)       { return rows.get(oid); }
    public Ref<T> ref(T row)       { return new Ref<>(row.oid(), this); }
    public Stream<T> stream()      { return rows.values().stream(); }
    public int size()              { return rows.size(); }
    public String name()           { return name; }
}
