package ch12.p4.geo;

import java.util.ArrayList;
import java.util.List;

public class Triangle implements GeometryObject {
    public static final List<Triangle> TRIANGLES = new ArrayList<>();

    private Point referencePoint;
    private final int side1, side2;
    private final double side1Side2Angle;       // độ
    private double side1OrientationAngle;

    public Triangle(Point p, int side1, int side2, double angle) {
        this.referencePoint = p;
        this.side1 = side1;
        this.side2 = side2;
        this.side1Side2Angle = angle;
        TRIANGLES.add(this);
    }

    public Shape shape()           { return Shape.TRIANGLE; }
    public Point referencePoint()  { return referencePoint; }
    public double area() {
        return 0.5 * side1 * side2
                * Math.sin(Math.toRadians(side1Side2Angle));
    }
    public double perimeter() {         // cạnh thứ ba theo định lý cos
        double a = Math.toRadians(side1Side2Angle);
        double side3 = Math.sqrt(side1 * side1 + side2 * side2
                - 2.0 * side1 * side2 * Math.cos(a));
        return side1 + side2 + side3;
    }
    public void translate(int dx, int dy) {
        referencePoint = new Point(referencePoint.x() + dx,
                                   referencePoint.y() + dy);
    }
    public void rotate(double angle) { side1OrientationAngle += angle; }
}
