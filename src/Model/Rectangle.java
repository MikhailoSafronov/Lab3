package Model;

public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String shapeColor, double width, double height) {
        super(shapeColor); // Виклик конструктора батьківського класу Shape
        this.width = width;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return String.format("Прямокутник | Колір: %-10s | Площа: %.2f | Ширина: %.1f, Висота: %.1f",
                shapeColor, calcArea(), width, height);
    }
}