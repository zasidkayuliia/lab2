package lab2.task2;

public class Square implements Shape2D {
    private final double side;

    public Square(final double side) {
        this.side = side;
    }

    @Override
    public double calculateArea() {
        return side * side;
    }

    @Override
    public String toString() {
        return "Square [side=" + side + "]";
    }
}
