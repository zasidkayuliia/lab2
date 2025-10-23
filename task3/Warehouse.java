package lab2.task3;
import java.util.ArrayList;
import java.util.List;

class Warehouse {
    private final List<StorageCell> cells;

    public Warehouse() {
        this.cells = new ArrayList<>();
    }

    public void addCell(final StorageCell cell) {
        cells.add(cell);
    }

    public void addProductToCell(final String cellId, final Product product) {
        for (final StorageCell cell : cells) {
            if (cellId.equalsIgnoreCase(cell.getCellId())) {
                cell.addProduct(product);
                return;
            }
        }
        System.out.println("Error: No cell found with ID " + cellId);
    }

    public void printAllProducts() {
        System.out.println("\n=== Warehouse Inventory ===");
        for (final StorageCell cell : cells) {
            cell.printProducts();
        }
    }
}
