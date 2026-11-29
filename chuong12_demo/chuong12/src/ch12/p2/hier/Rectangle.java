package ch12.p2.hier;

public class Rectangle extends GeometryObject {
    private final double width, height;

    public Rectangle(double x, double y, double width, double height) {
        super("rectangle", x, y);
        this.width = width;
        this.height = height;
    }

    @Override public double area() { return width * height; }
}
