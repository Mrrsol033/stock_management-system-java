package edu.istad.program.stock.util;

import edu.istad.program.stock.model.Product;
import edu.istad.program.stock.model.SaleRecord;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

import static java.awt.SystemColor.text;
import static org.nocrala.tools.texttablefmt.CellStyle.HorizontalAlign.center;

public class ViewUtil {

    // ANSI colors
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";

    // Generic print
    public static void print(String text, boolean newLine) {
        if (newLine) System.out.println(text);
        else System.out.print(text);
    }

    // Press ENTER
    public static void pressEnter() {
        System.out.print("\nPress ENTER to continue...");
        try {
            System.in.read();
        } catch (Exception ignored) {
        }
    }
    // -----------------------
    // HEADER
    // -----------------------
    public static void printHeader(String text) {
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX); // modern rounded
        table.setColumnWidth(0, 50, 100);

        CellStyle style = new CellStyle(center);
        table.addCell(BLUE + text + RESET, style);

        print(table.render(), true);
    }

    // -----------------------
    // PRODUCTS TABLE
    // -----------------------
    public static void printProducts(List<Product> products) {
        if (products == null || products.isEmpty()) {
            print(YELLOW + "No products found." + RESET, true);
            return;
        }

        Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        // Set column widths
        table.setColumnWidth(0, 10, 20);
        table.setColumnWidth(1, 20, 40);
        table.setColumnWidth(2, 10, 15);
        table.setColumnWidth(3, 10, 15);

        CellStyle header = new CellStyle(center);

        table.addCell(GREEN + "ID" + RESET, header);
        table.addCell(GREEN + "NAME" + RESET, header);
        table.addCell(GREEN + "PRICE ($)" + RESET, header);
        table.addCell(GREEN + "STOCK" + RESET, header);

        CellStyle row = new CellStyle(center);

        for (Product p : products) {
            table.addCell(p.getId(), row);
            table.addCell(p.getName(), row);
            table.addCell(String.valueOf(p.getPrice()), row);
            table.addCell(String.valueOf(p.getStock()), row);
        }

        print(table.render(), true);
    }

    // -----------------------
    // SALES TABLE
    // -----------------------
    public static void printSales(List<SaleRecord> sales) {
        if (sales == null || sales.isEmpty()) {
            print(YELLOW + "No sales recorded." + RESET, true);
            return;
        }

        Table table = new Table(5, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 10, 20);
        table.setColumnWidth(1, 20, 40);
        table.setColumnWidth(2, 5, 10);
        table.setColumnWidth(3, 10, 20);
        table.setColumnWidth(4, 10, 20);

        CellStyle header = new CellStyle(center);

        table.addCell(GREEN + "SALE ID" + RESET, header);
        table.addCell(GREEN + "PRODUCT" + RESET, header);
        table.addCell(GREEN + "QTY" + RESET, header);
        table.addCell(GREEN + "TOTAL ($)" + RESET, header);
        table.addCell(GREEN + "SOLD BY" + RESET, header);

        CellStyle row = new CellStyle(center);

        for (SaleRecord s : sales) {
            table.addCell(s.getId(), row);
            table.addCell(s.getProduct().getName(), row);
            table.addCell(String.valueOf(s.getQuantity()), row);
            table.addCell(String.valueOf(s.getTotal()), row);
            table.addCell(s.getSoldBy(), row);
        }

        print(table.render(), true);
    }

    // -----------------------
    // ADMIN MENU
    // -----------------------
    public static void printAdminMenu() {
//        printHeader("ADMIN MENU");
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 50, 90);
        CellStyle center = new CellStyle(CellStyle.HorizontalAlign.left);

// Add an empty top row for spacing
        table.addCell(BLUE + "ADMIN MENU" + RESET,center);
        // Menu rows with two-column alignment
        String row1 = String.format("%-25s %-25s", "1. Add", "2. Update");
        String row2 = String.format("%-25s %-25s", "3. Delete", "4. List");
        String row3 = String.format("%-25s %-25s", "5. Search", "6. Stock Summary");
        String row4 = String.format("%-25s %-25s", "7. Sales Summary", ""); // empty second column
        String row5 = String.format("%-25s %-25s", "0. Logout", ""); // logout row

        table.addCell(row1, center);
        table.addCell(row2, center);
        table.addCell(row3, center);
        table.addCell(row4, center);
        table.addCell(row5, center);

        print(table.render(), true);

    }

    // -----------------------
    // STAFF MENU
    // -----------------------
    public static void printStaffMenu(String username) {

        print("Logged in as: " + username, true);

        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 50, 100);
        CellStyle center = new CellStyle(CellStyle.HorizontalAlign.center);

        table.addCell(BLUE +"STAFF MENU"+ RESET,  center);
        // Menu rows (two-column alignment)
        String row1 = String.format("%-25s %-25s", "1. View Products", "2. Update Products");
        String row2 = String.format("%-25s %-25s", "3. Record Sale", "4. View Sales History");
        String row3 = String.format("%-25s %-25s", "0. Logout", ""); // single item row, second column empty

        table.addCell(row1, center);
        table.addCell(row2, center);
        table.addCell(row3, center);

        print(table.render(), true);
    }

    // -----------------------
// PAGINATED PRODUCTS
// -----------------------
    public static void printPagination(List<Product> products, int pageSize) {
        if (products == null || products.isEmpty()) {
            print(YELLOW + "No products to display." + RESET, true);
            return;
        }

        int totalItems = products.size();
        int totalPages = (int) Math.ceil((double) totalItems / pageSize);
        int currentPage = 1;

        while (true) {
            int fromIndex = (currentPage - 1) * pageSize;
            int toIndex = Math.min(fromIndex + pageSize, totalItems);
            List<Product> pageItems = products.subList(fromIndex, toIndex);

            // Header for page
            printHeader("Page " + currentPage + " of " + totalPages);

            // Create table
            Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            table.setColumnWidth(0, 10, 20);
            table.setColumnWidth(1, 20, 40);
            table.setColumnWidth(2, 10, 15);
            table.setColumnWidth(3, 10, 15);

            CellStyle header = new CellStyle(center);

            table.addCell(GREEN + "ID" + RESET, header);
            table.addCell(GREEN + "NAME" + RESET, header);
            table.addCell(GREEN + "PRICE ($)" + RESET, header);
            table.addCell(GREEN + "STOCK" + RESET, header);

            CellStyle row = new CellStyle(center);

            for (Product p : pageItems) {
                table.addCell(p.getId(), row);
                table.addCell(p.getName(), row);
                table.addCell(String.valueOf(p.getPrice()), row);
                table.addCell(String.valueOf(p.getStock()), row);
            }

            print(table.render(), true);

            // Navigation
            print("[N]ext Page | [P]revious Page | [E]xit", true);
            String choice = InputUtil.getText("Enter").trim().toUpperCase();

            if (choice.equals("N") && currentPage < totalPages) {
                currentPage++;
            } else if (choice.equals("P") && currentPage > 1) {
                currentPage--;
            } else if (choice.equals("E")) {
                break;
            } else {
                print(YELLOW + "Invalid choice!" + RESET, true);
            }
        }
    }

}
