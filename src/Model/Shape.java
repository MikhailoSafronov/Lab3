package Model;

/**
 * Абстрактний клас, що описує базову фігуру.
 * Реалізує інтерфейс Drawable.
 */
public abstract class Shape implements Drawable {
    protected String shapeColor; // Колір фігури

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }


    public abstract double calcArea();

    @Override
    public void draw() {

        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Фігура, колір: " + shapeColor;
    }
}