package edu.istad.program.stock.application;

import edu.istad.program.stock.model.User;
import edu.istad.program.stock.service.InventoryServiceImpl;
import edu.istad.program.stock.service.ProductServiceImpl;
import edu.istad.program.stock.service.SalesServiceImpl;
import edu.istad.program.stock.util.InputUtil;
import edu.istad.program.stock.util.ViewUtil;

public class StaffMenu {
    // In StaffMenu.java
    private final ProductServiceImpl productService = new ProductServiceImpl();
    private final SalesServiceImpl salesService = new SalesServiceImpl();
    private final InventoryServiceImpl inventoryService = new InventoryServiceImpl();

    public void show(User user) {
        while (true) {

            ViewUtil.printStaffMenu("staff");
            String choice = InputUtil.getText("Select option");

            switch (choice) {
                case "1" -> productService.viewAllProducts();
                case "2" -> productService.updateProduct();
                case "3" -> salesService.recordSale(user.getUsername());
                case "4" -> salesService.viewSalesHistory();
                case "0" -> { ViewUtil.print("Logged out.", true); return; }
                default -> ViewUtil.print("Invalid choice!", true);
            }
            ViewUtil.print(" ",true);
        }
    }
}