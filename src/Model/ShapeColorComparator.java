package Model;

import java.util.Comparator;

public class ShapeColorComparator implements Comparator<Shape> {
    @Override
    public int compare(Shape o1, Shape o2) {
        // Порівнюємо рядки (кольори)
        return o1.getShapeColor().compareTo(o2.getShapeColor());
    }
}
