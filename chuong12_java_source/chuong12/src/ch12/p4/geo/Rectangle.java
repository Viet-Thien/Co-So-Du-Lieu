package ch12.p4.geo;

import java.util.ArrayList;
import java.util.List;

/** class Rectangle : GeometryObject (extent Rectangles) */
public class Rectangle implements GeometryObject {
    public static final List<Rectangle> RECTANGLES = new ArrayList<>();

    private Point referencePoint;         // phải khai báo lại thuộc tính
    private final int length, height;
    private double orientationAngle;

    public Rectangle(Point p, int length, int height) {
        this.referencePoint = p;
        this.length = length;
        this.height = height;
        RECTANGLES.add(this);
    }

    public Shape shape()           { return Shape.RECTANGLE; }
    public Point referencePoint()  { return referencePoint; }
    public double perimeter()      { return 2.0 * (length + height); }
    public double area()           { return (double) length * height; }

    public void translate(int dx, int dy) {
        referencePoint = new Point(referencePoint.x() + dx,
                                   referencePoint.y() + dy);
    }
    public void rotate(double angle) { orientationAngle += angle; }
}
