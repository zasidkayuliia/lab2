package lab2.task2;

public class Pyramid implements Shape3D {
    private final double baseLength;
    private final double baseWidth;
    private final double height;

    public Pyramid(final double baseLength, final double baseWidth, final double height) {
        this.baseLength = baseLength;
        this.baseWidth = baseWidth;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        final double baseArea = baseLength * baseWidth;

        final double apothem1 = calculateApothem(baseWidth, height);
        final double apothem2 = calculateApothem(baseLength, height);

        final double sideArea1 = baseLength * apothem1;
        final double sideArea2 = baseWidth * apothem2;

        return baseArea + sideArea1 + sideArea2;
    }

    private double calculateApothem(final double baseSide, final double height) {
        final double halfBase = baseSide * GeometryUtils.HALF;
        return Math.sqrt(halfBase * halfBase + height * height);
    }
    @Override
    public double calculateVolume() {
        return GeometryUtils.ONE_THIRD * baseLength * baseWidth * height;
    }

    @Override
    public String toString() {
        return "Pyramid [baseLength=" + baseLength + ", baseWidth=" + baseWidth + ", height=" + height + "]";
    }
}
