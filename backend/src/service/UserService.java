package service;

import dao.UserDAO;
import model.User;

public class UserService {

    private final UserDAO userDAO;

    public UserService() {
        userDAO = new UserDAO();
    }

    // Register User
    public boolean registerUser(User user) {

        if (user == null) {
            return false;
        }

        if (user.getName() == null || user.getName().trim().isEmpty()) {
            return false;
        }

        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            return false;
        }

        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            return false;
        }

        if (user.getRole() == null || user.getRole().trim().isEmpty()) {
            return false;
        }

        return userDAO.registerUser(user);
    }

    // Login User
    public User loginUser(String email, String password) {

        if (email == null || email.trim().isEmpty()) {
            return null;
        }

        if (password == null || password.trim().isEmpty()) {
            return null;
        }

        return userDAO.loginUser(email, password);
    }

    // Check Login Credentials
    public boolean validateLogin(String email, String password) {
        return loginUser(email, password) != null;
    }

    // Get User Role
    public String getUserRole(String email, String password) {

        User user = loginUser(email, password);

        if (user != null) {
            return user.getRole();
        }

        return null;
    }

    // Check if User is Author
    public boolean isAuthor(String email, String password) {

        User user = loginUser(email, password);

        return user != null &&
               "Author".equalsIgnoreCase(user.getRole());
    }

    // Check if User is Client
    public boolean isClient(String email, String password) {

        User user = loginUser(email, password);

        return user != null &&
               "Client".equalsIgnoreCase(user.getRole());
    }

    // Check if User is Cloud Provider
    public boolean isCloudProvider(String email, String password) {

        User user = loginUser(email, password);

        return user != null &&
               "Cloud".equalsIgnoreCase(user.getRole());
    }
}