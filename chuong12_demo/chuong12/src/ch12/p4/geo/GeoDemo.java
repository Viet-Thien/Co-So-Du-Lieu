package ch12.p4.geo;

import java.util.List;
import ch12.p4.geo.GeometryObject.Point;

public class GeoDemo {
    public static void main(String[] args) {
        List<GeometryObject> all = List.of(
                new Rectangle(new Point(0, 0), 4, 3),
                new Triangle(new Point(1, 1), 3, 4, 90),
                new Circle(new Point(2, 2), 5));
        for (GeometryObject g : all) {
            g.translate(10, 10);
            System.out.printf(java.util.Locale.US, "%-9s ref=%s area=%.2f perimeter=%.2f%n",
                    g.shape(), g.referencePoint(), g.area(), g.perimeter());
        }
    }
}
