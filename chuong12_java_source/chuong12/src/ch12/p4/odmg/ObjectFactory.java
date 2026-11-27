package ch12.p4.odmg;

/** Đối tượng nhà máy: chỉ có thao tác new() sinh đối tượng mới. */
public interface ObjectFactory<T> {
    T newObject();
}
