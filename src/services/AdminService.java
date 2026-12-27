package services;

import models.*;
import exceptions.*;

public class AdminService {
    private Admin admin = new Admin(1, "Admin", "", "aqeel", "12345");

    public Admin login(String username, String password) throws InvalidLoginException {
        if (username.isEmpty() || password.isEmpty()) {
            throw new InvalidLoginException("Plz Enter Username and Password");
        }
        if (admin.checkLogin(username, password)) {
            return admin;
        } else {
            throw new InvalidLoginException("Invalid username or Password");
        }
    }

}
