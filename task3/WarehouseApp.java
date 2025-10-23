package lab2.task3;

public class WarehouseApp {
    public static void main(final String[] args) {
        final Warehouse warehouse = new Warehouse();

        final StorageCell cellA = new StorageCell("A1", 10.0, 10.0, 10.0);
        final StorageCell cellB = new StorageCell("B1", 5.0, 5.0, 5.0);

        warehouse.addCell(cellA);
        warehouse.addCell(cellB);

        final Product box = new Product("Box", 8.0, 8.0, 8.0);
        final Product phone = new Product("Phone", 3.0, 3.0, 2.0);
        final Product laptop = new Product("Laptop", 15.0, 10.0, 2.0); // Too large for small cell

        cellA.addProduct(box);
        cellA.addProduct(phone);
        cellB.addProduct(phone);
        cellB.addProduct(phone);
        cellB.addProduct(phone);
        cellB.addProduct(phone);
        cellB.addProduct(phone);

        try {
            cellB.addProduct(laptop);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        warehouse.printAllProducts();
    }
}