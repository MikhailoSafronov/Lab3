package Model;

public class Triangle extends Shape {
    private double a, b, c; // Сторони трикутника

    public Triangle(String shapeColor, double a, double b, double c) {
        super(shapeColor);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double calcArea() {
        // Обчислення за формулою Герона
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public String toString() {
        return String.format("Трикутник  | Колір: %-10s | Площа: %.2f | Сторони: %.1f, %.1f, %.1f",
                shapeColor, calcArea(), a, b, c);
    }
}