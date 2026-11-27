package ch12.p2.hier;

public interface Engineer {
    default double salary() { return 100_000; }
}
