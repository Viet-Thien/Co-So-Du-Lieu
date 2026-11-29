package ch12.p4.emp;

public class DnameNotValidException extends Exception {
    private static final long serialVersionUID = 1L;

    public DnameNotValidException(String dname) {
        super("dname_not_valid: " + dname);
    }
}
