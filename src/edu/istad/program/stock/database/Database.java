package edu.istad.program.stock.database;

import edu.istad.program.stock.model.Product;
import edu.istad.program.stock.model.Role;
import edu.istad.program.stock.model.SaleRecord;
import edu.istad.program.stock.model.User;
import edu.istad.program.stock.util.IdGenerator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private static Database instance;

    public final List<Product> products = new ArrayList<>();
    public final List<SaleRecord> sales = new ArrayList<>();
    public final List<User> users = new ArrayList<>();

    private Database() {
        // Default users
        users.add(new User("admin", "admin123", new Role("ADMIN")));
        users.add(new User("staff", "staff123", new Role("STAFF")));


        // Sample products
        products.add(new Product(IdGenerator.generate(), "MacBook Pro", new BigDecimal("2399.99"), 5));
        products.add(new Product(IdGenerator.generate(), "iPhone 15", new BigDecimal("999.99"), 20));
        products.add(new Product(IdGenerator.generate(), "AirPods Pro", new BigDecimal("249.99"), 2));
        products.add(new Product(IdGenerator.generate(), "Magic Keyboard", new BigDecimal("129.99"), 15));
    }

    public static Database getInstance() {
        if (instance == null) instance = new Database();
        return instance;
    }
}