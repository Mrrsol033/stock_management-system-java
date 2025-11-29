package edu.istad.program.stock.service;

import edu.istad.program.stock.database.Database;
import edu.istad.program.stock.model.Product;
import edu.istad.program.stock.util.IdGenerator;
import edu.istad.program.stock.util.InputUtil;
import edu.istad.program.stock.util.ViewUtil;

import java.math.BigDecimal;
import java.util.List;

public class ProductServiceImpl implements BaseService {

    private final Database db = Database.getInstance();

    // -------------------------
    // ADD PRODUCT
    // -------------------------
    public void addProduct() {
        ViewUtil.printHeader("ADD NEW PRODUCT");

        String id = IdGenerator.generate();
        String name = InputUtil.getText("Product Name");
        BigDecimal price = InputUtil.getPrice("Price ($)");
        int stock = InputUtil.getInt("Initial Stock");

        db.products.add(new Product(id, name, price, stock));

        ViewUtil.print("✔ Product added successfully! ID: " + id, true);
        ViewUtil.pressEnter();
    }

    // -------------------------
    // UPDATE PRODUCT
    // -------------------------
    public void updateProduct() {
        ViewUtil.printHeader("UPDATE PRODUCT");

        String id = InputUtil.getText("Enter Product ID");
        Product p = findById(id);

        if (p == null) {
            ViewUtil.print("❌ Product not found!", true);
            ViewUtil.pressEnter();
            return;
        }

        ViewUtil.print("Leave input EMPTY to skip a field.\n", true);

        // Name
        String newName = InputUtil.getText("New Product Name");
        if (!newName.trim().isEmpty()) p.setName(newName.trim());

        // Price
        String newPriceStr = InputUtil.getText("New Price ($)");
        if (!newPriceStr.trim().isEmpty()) {
            try {
                p.setPrice(new BigDecimal(newPriceStr.trim()));
            } catch (Exception e) {
                ViewUtil.print("⚠ Invalid price. Price unchanged.", true);
            }
        }

        // Stock
        String newStockStr = InputUtil.getText("New Stock Quantity");
        if (!newStockStr.trim().isEmpty()) {
            try {
                p.setStock(Integer.parseInt(newStockStr.trim()));
            } catch (Exception e) {
                ViewUtil.print("⚠ Invalid stock. Stock unchanged.", true);
            }
        }

        ViewUtil.print("✔ Product updated successfully!", true);
        ViewUtil.pressEnter();
    }

    // -------------------------
    // DELETE PRODUCT
    // -------------------------
    public void deleteProduct() {
        ViewUtil.printHeader("DELETE PRODUCT");

        String id = InputUtil.getText("Enter Product ID to delete");
        boolean removed = db.products.removeIf(p -> p.getId().equalsIgnoreCase(id));

        ViewUtil.print(removed ? "✔ Product deleted!" : "❌ Product not found!", true);
        ViewUtil.pressEnter();
    }

    // -------------------------
    // VIEW ALL PRODUCTS
    // -------------------------
    public void viewAllProducts() {
        ViewUtil.printHeader("ALL PRODUCTS");

        if (db.products.isEmpty()) {
            ViewUtil.print("No products to display.", true);
            ViewUtil.pressEnter();
            return;
        }
        // 5 products per page
        ViewUtil.printPagination(db.products, 5);
    }

    // -------------------------
    // SEARCH PRODUCT
    // -------------------------
    public void searchProduct() {
        ViewUtil.printHeader("SEARCH PRODUCT");

        String keyword = InputUtil.getText("Enter keyword").toLowerCase();

        List<Product> results = db.products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword))
                .toList();

        ViewUtil.printHeader("SEARCH RESULTS");

        if (results.isEmpty()) {
            ViewUtil.print("No matching products.", true);
        } else {
            ViewUtil.printProducts(results);
        }

        ViewUtil.pressEnter();
    }

    // -------------------------
    // FIND BY ID
    // -------------------------
    public Product findById(String id) {
        return db.products.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // -------------------------
    // VIEW PRODUCTS WITH PAGINATION
    // -------------------------

}
