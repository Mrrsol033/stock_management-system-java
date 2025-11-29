package edu.istad.program.stock.service;

import edu.istad.program.stock.database.Database;
import edu.istad.program.stock.model.Product;
import edu.istad.program.stock.util.InputUtil;
import edu.istad.program.stock.util.ViewUtil;

import java.util.List;

public class InventoryServiceImpl implements BaseService {

    private final Database db = Database.getInstance();
    private final ProductServiceImpl productService = new ProductServiceImpl();

    // Update stock quantity
    public void updateStockQuantity() {
        ViewUtil.printHeader("UPDATE STOCK QUANTITY");

        String id = InputUtil.getText("Enter Product ID: ");
        Product p = productService.findById(id);

        if (p == null) {
            ViewUtil.print("❌ Product not found!", true);
            ViewUtil.pressEnter();
            return;
        }

        ViewUtil.print("Current Stock: " + p.getStock(), true);
        int newStock = InputUtil.getInt("New Stock Quantity: ");

        p.setStock(newStock);
        ViewUtil.print("✔ Stock updated successfully!", true);

        ViewUtil.pressEnter();
    }

    // Show all stocks
    public void viewCurrentStock() {
        ViewUtil.printHeader("CURRENT STOCK LEVELS");
        ViewUtil.printProducts(db.products);
        ViewUtil.pressEnter();
    }

    // Low stock alert (<=5)
    public void lowStockAlert() {
        List<Product> low = db.products.stream()
                .filter(p -> p.getStock() <= 5)
                .toList();

        if (low.isEmpty()) return;

        ViewUtil.printHeader("⚠ LOW STOCK ALERT!");
        ViewUtil.printProducts(low);
        ViewUtil.pressEnter();
    }
}
