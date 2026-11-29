package ch12.p4.odmg;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDatabase implements Database {
    private final Map<String, Object> names = new HashMap<>();
    private String databaseName;
    private int openMode;
    private boolean open;

    @Override public void open(String databaseName, int openMode) {
        this.databaseName = databaseName;
        this.openMode = openMode;
        this.open = true;
    }
    @Override public void close() { open = false; }

    @Override public void bind(Object o, String name) {
        if (!open) throw new IllegalStateException("Database chưa mở");
        if (names.containsKey(name))
            throw new IllegalArgumentException("Tên đã tồn tại: " + name);
        names.put(name, o);
    }
    @Override public Object unbind(String name) { return names.remove(name); }

    @Override public Object lookup(String name) {
        if (!open) throw new IllegalStateException("Database chưa mở");
        return names.get(name);
    }

    public String name()    { return databaseName; }
    public int openMode()   { return openMode; }
    public boolean isOpen() { return open; }
}
