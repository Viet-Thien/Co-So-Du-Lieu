package ch12.p3;

/** REF (T) SCOPE (bảng): chỉ chứa OID, giải tham chiếu qua bảng scope. */
public record Ref<T extends DbObject>(long oid, Table<T> scope) {
    public T deref() {                 // tương đương ký hiệu "->" của SQL
        return scope.byOid(oid);
    }
}
