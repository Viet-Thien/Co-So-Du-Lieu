package ch12.p3;

/** Đối tượng có OID do hệ thống sinh: REF IS SYSTEM GENERATED. */
public abstract class DbObject {
    private static long counter = 0;
    private final long oid = ++counter;

    public long oid() { return oid; }
}
