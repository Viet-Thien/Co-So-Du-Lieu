package ch12.p5;

/** Quan hệ M:N có thuộc tính Hours được ánh xạ thành một lớp riêng. */
public class WorksOn {
    private final double hours;
    private final Employee employee;
    private final Project project;

    public WorksOn(Employee e, Project p, double hours) {
        this.employee = e;
        this.project = p;
        this.hours = hours;
        e.projects().add(this);      // inverse Employee::Projects
        p.workers().add(this);       // inverse Project::Workers
    }

    public double hours()        { return hours; }
    public Employee employee()   { return employee; }
    public Project project()     { return project; }
}
