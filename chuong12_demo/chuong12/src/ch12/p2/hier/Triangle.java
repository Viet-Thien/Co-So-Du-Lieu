package ch12.p2.hier;

public class Triangle extends GeometryObject {
    private final double side1, side2, angle;   // góc giữa hai cạnh (độ)

    public Triangle(double x, double y, double s1, double s2, double angle) {
        super("triangle", x, y);
        this.side1 = s1;
        this.side2 = s2;
        this.angle = angle;
    }

    @Override public double area() {
        return 0.5 * side1 * side2 * Math.sin(Math.toRadians(angle));
    }
}
