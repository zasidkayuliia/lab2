package lab2.task2;

public class GeometryApp {
    private static final double BASE = 5.0;
    private static final double HEIGHT = 3.0;
    private static final double SIDE = 4.0;
    private static final double WIDTH = 6.0;
    private static final double RADIUS = 2.5;

    public static void main(final String[] args) {
        final Shape2D triangle = new Triangle(BASE, HEIGHT);
        final Shape2D square = new Square(SIDE);
        final Shape2D rectangle = new Rectangle(WIDTH, HEIGHT);
        final Shape2D circle = new Circle(RADIUS);

        final Shape3D cube = new Cube(SIDE);
        final Shape3D pyramid = new Pyramid(BASE, BASE, HEIGHT);
        final Shape3D sphere = new Sphere(RADIUS);

        System.out.println("2D Shapes:");
        ShapePrinter.printShapeInfo(triangle);
        ShapePrinter.printShapeInfo(square);
        ShapePrinter.printShapeInfo(rectangle);
        ShapePrinter.printShapeInfo(circle);

        System.out.println("3D Shapes:");
        ShapePrinter.printShapeInfo(cube);
        ShapePrinter.printShapeInfo(pyramid);
        ShapePrinter.printShapeInfo(sphere);
    }
}
