package ch12.p5;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private short pnumber;
    private String pname;
    private List<WorksOn> workers = new ArrayList<>();     // inverse

    public Project(int pnumber, String pname) {
        this.pnumber = (short) pnumber;
        this.pname = pname;
    }

    public String pname()           { return pname; }
    public List<WorksOn> workers()  { return workers; }
}
