package View;

import Model.Shape;

public class ShapeView {

    /**
     * Друкує заголовок для секції виводу.
     * @param message Заголовок для друку
     */
    public void printMessage(String message) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println(message);
        System.out.println("=".repeat(40));
    }

    /**
     * Друкує масив фігур.
     * @param shapes Масив фігур для відображення
     */
    public void printShapes(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            System.out.println("Набір даних порожній.");
            return;
        }
        for (Shape shape : shapes) {
            // Використовуємо перевизначений метод toString() з кожної фігури
            System.out.println(shape);
        }
    }

    /**
     * Друкує загальну площу.
     * @param totalArea Значення площі
     * @param shapeType Тип фігури (опціонально)
     */
    public void printTotalArea(double totalArea, String shapeType) {
        if (shapeType == null || shapeType.isEmpty()) {
            System.out.printf("Сумарна площа всіх фігур: %.2f\n", totalArea);
        } else {
            System.out.printf("Сумарна площа для фігур типу '%s': %.2f\n", shapeType, totalArea);
        }
    }
}
