package service;

import model.User;

public class AuthorizationService {

    public static void checkRole(User user, String requiredRole) {
        if (user == null || !user.getRole().equalsIgnoreCase(requiredRole)) {
            throw new RuntimeException("Access denied.");
        }
    }

    public static void requireAdmin(User user) {
    if (user == null || !user.getRole().equalsIgnoreCase("ADMIN")) {
        throw new RuntimeException("Admin access required.");
        }
    }


}

