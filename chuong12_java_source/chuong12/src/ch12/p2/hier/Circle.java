package ch12.p2.hier;

public class Circle extends GeometryObject {
    private final double radius;

    public Circle(double x, double y, double radius) {
        super("circle", x, y);
        this.radius = radius;
    }

    @Override public double area() { return Math.PI * radius * radius; }
}
