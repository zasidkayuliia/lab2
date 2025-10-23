package lab2.task3;
import java.util.ArrayList;
import java.util.List;

class StorageCell {
    private static final int MAX_CAPACITY = 5;

    private final String cellId;
    private final double width;
    private final double height;
    private final double depth;
    private final List<Product> products;

    public StorageCell(final String cellId, final double width, final double height, final double depth) {
        this.cellId = cellId;
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.products = new ArrayList<>();
    }

    public String getCellId() {
        return cellId;
    }

    public void addProduct(final Product product) {
        if (!canFitProduct(product)) {
            throw new IllegalArgumentException("Error: The product does not fit into the cell " + cellId);
        }

        if (products.size() >= MAX_CAPACITY) {
            System.out.println("Warning: Cell " + cellId + " is full! Cannot add more products.");
            return;
        }

        products.add(product);
    }

    private boolean canFitProduct(final Product product) {
        return product.getWidth() <= width
                && product.getHeight() <= height
                && product.getDepth() <= depth;
    }

    public void printProducts() {
        System.out.println("Storage Cell " + cellId + " contains:");
        if (products.isEmpty()) {
            System.out.println("  (No products)");
            return;
        }
        for (final Product product : products) {
            System.out.println("  " + product);
        }
    }
}




