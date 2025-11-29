package edu.istad.program.stock.application;

import edu.istad.program.stock.model.User;
import edu.istad.program.stock.service.*;
import edu.istad.program.stock.util.InputUtil;
import edu.istad.program.stock.util.ViewUtil;

public class AdminMenu {
    // In AdminMenu.java
    private final ProductServiceImpl productService = new ProductServiceImpl();
    private final ReportServiceImpl reportService = new ReportServiceImpl();

    public void show(User user) {
        while (true) {

            ViewUtil.printAdminMenu();
            String choice = InputUtil.getText("Select option");

            switch (choice) {
                case "1" -> productService.addProduct();
                case "2" -> productService.updateProduct();
                case "3" -> productService.deleteProduct();
                case "4" -> productService.viewAllProducts();
                case "5" -> productService.searchProduct();
                case "6" -> reportService.stockSummary();
                case "7" -> reportService.salesSummary();
                case "8" -> reportService.totalStockValue();
                case "0" -> { ViewUtil.print("Logged out.", true); return; }
                default -> ViewUtil.print("Invalid option!", true);
            }
            ViewUtil.print(choice, true);
        }
    }
}