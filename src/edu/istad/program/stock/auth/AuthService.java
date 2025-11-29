package edu.istad.program.stock.auth;


import edu.istad.program.stock.model.User;


public interface AuthService {
    User login(String username, String password);
}