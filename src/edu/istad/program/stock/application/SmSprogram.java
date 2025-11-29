package edu.istad.program.stock.application;

import edu.istad.program.stock.auth.AuthServiceImpl;
import edu.istad.program.stock.model.User;
import edu.istad.program.stock.util.InputUtil;
import edu.istad.program.stock.util.ViewUtil;

public class SmSprogram {
    public static void main(String[] args) {
        AuthServiceImpl auth = new AuthServiceImpl();
        AdminMenu adminMenu = new AdminMenu();
        StaffMenu staffMenu = new StaffMenu();

        while (true) {
            ViewUtil.printHeader("STOCK MANAGEMENT SYSTEM");

            // STEP 1 — Choose user type
            ViewUtil.print("Choose User Type:", true);
            ViewUtil.print("1. Admin", true);
            ViewUtil.print("2. Staff", true);
            int selected = InputUtil.getInt("Select option");

            // Validate selection
            if (selected != 1 && selected != 2) {
                ViewUtil.print("Invalid option!", true);
                continue;
            }

            // STEP 2 — Login
            ViewUtil.print("Login to continue", true);
            String username = InputUtil.getText("Username");
            String password = InputUtil.getText("Password");

            User user = auth.login(username, password);

            // STEP 3 — Check credentials
            if (user == null) {
                ViewUtil.print("Invalid credentials!", true);
                continue;
            }

            // STEP 4 — Check if role matches selected option
            String role = user.getRole().getName();

            if (selected == 1 && !role.equalsIgnoreCase("ADMIN")) {
                ViewUtil.print("You are not an ADMIN!", true);
                continue;
            }

            if (selected == 2 && !role.equalsIgnoreCase("STAFF")) {
                ViewUtil.print("You are not a STAFF!", true);
                continue;
            }

            // STEP 5 — Successful login
            ViewUtil.print("Welcome, " + user.getUsername() + "!", true);
            ViewUtil.print(" ", true);

            // STEP 6 — Show correct menu
            if (role.equalsIgnoreCase("ADMIN")) {
                adminMenu.show(user);
            } else {
                staffMenu.show(user);
            }
        }
    }
}
