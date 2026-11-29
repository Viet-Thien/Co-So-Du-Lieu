package ch12.p4.geo;

import java.util.ArrayList;
import java.util.List;

public class Circle implements GeometryObject {
    public static final List<Circle> CIRCLES = new ArrayList<>();

    private Point referencePoint;
    private final int radius;

    public Circle(Point p, int radius) {
        this.referencePoint = p;
        this.radius = radius;
        CIRCLES.add(this);
    }

    public Shape shape()           { return Shape.CIRCLE; }
    public Point referencePoint()  { return referencePoint; }
    public double perimeter()      { return 2 * Math.PI * radius; }
    public double area()           { return Math.PI * radius * radius; }
    public void translate(int dx, int dy) {
        referencePoint = new Point(referencePoint.x() + dx,
                                   referencePoint.y() + dy);
    }
    public void rotate(double angle) { /* hình tròn: không đổi */ }
}
