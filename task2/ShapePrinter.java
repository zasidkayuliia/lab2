package lab2.task2;

public class ShapePrinter {

    public static void printShapeInfo(final Shape2D shape) {
        System.out.println(shape);

        final double area = shape.calculateArea();
        System.out.println("Area: " + String.format("%.2f", area));

        if (shape instanceof Shape3D) {
            final Shape3D shape3D = (Shape3D) shape;
            final double volume = shape3D.calculateVolume();
            System.out.println("Volume: " + String.format("%.2f", volume));
        }

        System.out.println("---------------------------");
    }
}
