package lab2.task3;

class Product {
    private final String name;
    private final double width;
    private final double height;
    private final double depth;

    public Product(final String name, final double width, final double height, final double depth) {
        this.name = name;
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double getDepth() {
        return depth;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("Product{name='%s', width=%.2f, height=%.2f, depth=%.2f}",
                name, width, height, depth);
    }
}

