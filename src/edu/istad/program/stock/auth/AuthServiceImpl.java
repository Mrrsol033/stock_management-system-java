package edu.istad.program.stock.auth;

import edu.istad.program.stock.database.Database;
import edu.istad.program.stock.model.User;

public class AuthServiceImpl implements AuthService {
    private final Database db = Database.getInstance();

    @Override
    public User login(String username, String password) {
            return db.users.stream()
                    .filter(u -> u.getUsername().equalsIgnoreCase(username) && u.getPassword().equals(password))
                    .findFirst()
                    .orElse(null);
    }

}