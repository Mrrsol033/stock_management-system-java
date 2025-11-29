package edu.istad.program.stock.service;

import edu.istad.program.stock.database.Database;
import edu.istad.program.stock.model.Product;
import edu.istad.program.stock.model.SaleRecord;
import edu.istad.program.stock.util.ViewUtil;

import java.math.BigDecimal;

public class ReportServiceImpl implements BaseService {

    private final Database db = Database.getInstance();

    // =====================================================
    //                  STOCK SUMMARY
    // =====================================================
    public void stockSummary() {
        ViewUtil.printHeader("STOCK SUMMARY REPORT");

        long totalProducts = db.products.size();
        int totalUnits = db.products.stream()
                .mapToInt(Product::getStock)
                .sum();
        long lowStock = db.products.stream()
                .filter(p -> p.getStock() <= 5)
                .count();

        System.out.println("Total Product Types : " + totalProducts);
        System.out.println("Total Units in Stock: " + totalUnits);
        System.out.println("Low Stock Items (≤ 5): " + lowStock);
        System.out.println();

        ViewUtil.pressEnter();
    }

    // =====================================================
    //                  SALES SUMMARY
    // =====================================================
    public void salesSummary() {
        ViewUtil.printHeader("SALES SUMMARY");

        if (db.sales.isEmpty()) {
            ViewUtil.print("No sales recorded yet.", true);
            ViewUtil.pressEnter();
            return;
        }

        BigDecimal totalRevenue = db.sales.stream()
                .map(SaleRecord::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("Total Sales Count : " + db.sales.size());
        System.out.println("Total Revenue     : $" + totalRevenue);
        System.out.println();

        ViewUtil.pressEnter();
    }

    // =====================================================
    //               TOTAL STOCK VALUE
    // =====================================================
    public void totalStockValue() {
        ViewUtil.printHeader("INVENTORY VALUE");

        BigDecimal totalValue = db.products.stream()
                .map(p -> p.getPrice().multiply(BigDecimal.valueOf(p.getStock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("Total Inventory Value: $" + totalValue);
        System.out.println();

        ViewUtil.pressEnter();
    }
}
