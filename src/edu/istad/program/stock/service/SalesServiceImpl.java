package edu.istad.program.stock.service;

import edu.istad.program.stock.database.Database;
import edu.istad.program.stock.model.Product;
import edu.istad.program.stock.model.SaleRecord;
import edu.istad.program.stock.util.*;

import java.math.BigDecimal;

public class SalesServiceImpl implements BaseService {

    private final Database db = Database.getInstance();
    private final ProductServiceImpl productService = new ProductServiceImpl();

    // ==========================
    //        RECORD SALE
    // ==========================
    public void recordSale(String soldBy) {
        ViewUtil.printHeader("RECORD SALE");

        String id = InputUtil.getText("Product ID");
        Product p = productService.findById(id);

        if (p == null) {
            ViewUtil.print("Product not found!", true);
            ViewUtil.pressEnter();
            return;
        }

        ViewUtil.print("Product: " + p.getName() + " | Stock: " + p.getStock(), true);
        int qty = InputUtil.getInt("Quantity");

        if (qty > p.getStock()) {
            ViewUtil.print("Not enough stock! Available: " + p.getStock(), true);
            ViewUtil.pressEnter();
            return;
        }

        // Update stock
        p.setStock(p.getStock() - qty);

        // Create sale record
        SaleRecord sale = new SaleRecord(IdGenerator.generate(), p, qty, soldBy);
        db.sales.add(sale);

        // Show total automatically
        ViewUtil.print("SALE SUCCESSFUL! Total: $" + sale.getTotal(), true);
        ViewUtil.pressEnter();
    }

    // ==========================
    //     VIEW SALES HISTORY
    // ==========================
    public void viewSalesHistory() {
        ViewUtil.printHeader("SALES HISTORY");

        if (db.sales.isEmpty()) {
            ViewUtil.print("No sales recorded yet.", true);
        } else {
            ViewUtil.printSales(db.sales);
        }

        ViewUtil.pressEnter();
    }
}
