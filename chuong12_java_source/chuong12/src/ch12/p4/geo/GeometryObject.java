package ch12.p4.geo;

/** interface GeometryObject: chỉ có hành vi (":" → implements). */
public interface GeometryObject {
    enum Shape { RECTANGLE, TRIANGLE, CIRCLE }
    record Point(int x, int y) { }

    Shape shape();
    Point referencePoint();
    double perimeter();
    double area();
    void translate(int xTranslation, int yTranslation);
    void rotate(double angleOfRotation);
}
