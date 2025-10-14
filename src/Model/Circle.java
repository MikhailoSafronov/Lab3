package Model;

public class Circle extends Shape {
    private double radius;

    public Circle(String shapeColor, double radius) {
        super(shapeColor);
        this.radius = radius;
    }

    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return String.format("Коло       | Колір: %-10s | Площа: %.2f | Радіус: %.1f",
                shapeColor, calcArea(), radius);
    }
}