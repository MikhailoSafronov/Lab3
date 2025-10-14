package Controller;
import Model.*;
import View.*;
import java.util.Arrays;

public class ShapeController {

    private Shape[] shapes;
    private final ShapeView view;

    public ShapeController() {
        this.shapes = generateShapes();
        this.view = new ShapeView();
    }

    // Головний метод, що запускає всю логіку
    public void run() {
        // Відображення початкового набору
        view.printMessage("Початковий набір даних");
        view.printShapes(shapes);

        // Обчислення сумарної площі
        view.printMessage("Обчислення площі");
        calculateAndPrintTotalArea();
        calculateAndPrintAreaForType("Rectangle");

        // Сортування за площею
        view.printMessage("Сортування за збільшенням площі");
        sortByArea();
        view.printShapes(shapes);

        // Сортування за кольором
        view.printMessage("Сортування за кольором (за алфавітом)");
        sortByColor();
        view.printShapes(shapes);
    }

    // Метод для створення початкових даних (частина логіки контролера)
    private Shape[] generateShapes() {
        return new Shape[]{
                new Rectangle("Синій", 10, 5),
                new Circle("Червоний", 8),
                new Triangle("Зелений", 5, 6, 7),
                new Rectangle("Червоний", 3, 4),
                new Circle("Синій", 12.5),
                new Triangle("Жовтий", 10, 10, 12),
                new Rectangle("Зелений", 7, 8),
                new Circle("Жовтий", 4),
                new Triangle("Синій", 3, 4, 5),
                new Rectangle("Білий", 11, 2)
        };
    }

    // Методи, що викликають логіку Моделі
    private void calculateAndPrintTotalArea() {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calcArea();
        }
        view.printTotalArea(totalArea, null);
    }

    private void calculateAndPrintAreaForType(String typeName) {
        double totalArea = 0;
        for (Shape shape : shapes) {
            // Перевіряємо, чи належить об'єкт до потрібного класу
            if (shape.getClass().getSimpleName().equalsIgnoreCase(typeName)) {
                totalArea += shape.calcArea();
            }
        }
        view.printTotalArea(totalArea, typeName);
    }

    private void sortByArea() {
        // Використовуємо наш Comparator з Моделі
        Arrays.sort(shapes, new ShapeAreaComparator());
    }

    private void sortByColor() {
        // Використовуємо наш Comparator з Моделі
        Arrays.sort(shapes, new ShapeColorComparator());
    }
}
