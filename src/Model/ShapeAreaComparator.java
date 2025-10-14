package Model;

import java.util.Comparator;

public class ShapeAreaComparator implements Comparator<Shape> {
    @Override
    public int compare(Shape o1, Shape o2) {
        // Порівнюємо площі
        return Double.compare(o1.calcArea(), o2.calcArea());
    }
}
