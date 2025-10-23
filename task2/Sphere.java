package lab2.task2;

public class Sphere implements Shape3D {
    private final double radius;

    public Sphere(final double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return GeometryUtils.FOUR * GeometryUtils.PI * Math.pow(radius, 2);
    }

    @Override
    public double calculateVolume() {
        return GeometryUtils.FOUR_THIRDS * GeometryUtils.PI * Math.pow(radius, 3);
    }

    @Override
    public String toString() {
        return "Sphere [radius=" + radius + "]";
    }
}
