package ch12.p2.hier;

/** GEOMETRY_OBJECT: lớp cha trừu tượng, area() được định nghĩa lại. */
public abstract class GeometryObject {
    protected final String shape;
    protected double refX, refY;               // Reference_point

    protected GeometryObject(String shape, double x, double y) {
        this.shape = shape;
        this.refX = x;
        this.refY = y;
    }

    public abstract double area(); // đa hình: mỗi lớp con một cách

    @Override
    public String toString() {
        return String.format(java.util.Locale.US, "%-9s area = %.2f", shape, area());
    }
}
