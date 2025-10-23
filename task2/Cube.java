package lab2.task2;

public class Cube implements Shape3D {
    private final double side;
    private static final int SIDES = 6;

    public Cube(final double side) {
        this.side = side;
    }

    @Override
    public double calculateArea() {
        return SIDES * Math.pow(side, 2);
    }

    @Override
    public double calculateVolume() {
        return Math.pow(side, 3);
    }

    @Override
    public String toString() {
        return "Cube [side=" + side + "]";
    }
}
