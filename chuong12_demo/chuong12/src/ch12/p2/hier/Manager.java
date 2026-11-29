package ch12.p2.hier;

public interface Manager {
    default double salary() { return 120_000; }
}
