package lab2.task2;

public class Triangle implements Shape2D {
    private final double base;
    private final double height;

    public Triangle(final double base, final double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return GeometryUtils.HALF * base * height;
    }

    @Override
    public String toString() {
        return "Triangle [base=" + base + ", height=" + height + "]";
    }
}
