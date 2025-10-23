package lab2.task2;

public class Circle implements Shape2D {
    private final double radius;

    public Circle(final double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return GeometryUtils.PI * Math.pow(radius, 2);
    }

    @Override
    public String toString() {
        return "Circle [radius=" + radius + "]";
    }
}
