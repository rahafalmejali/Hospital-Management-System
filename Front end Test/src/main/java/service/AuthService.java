package service;

import config.SecurityConfig;
import model.User;
import repository.UserRepository;
import security.PasswordHasher;
import util.LoggerUtil;

import java.util.HashMap;
import java.util.Map;

public class AuthService {

    private final UserRepository userRepo = new UserRepository();
    private static final Map<String, Integer> loginAttempts = new HashMap<>();

    public User login(String username, String password) {

        if (loginAttempts.getOrDefault(username, 0) >= SecurityConfig.MAX_LOGIN_ATTEMPTS) {
            throw new RuntimeException("Account locked due to too many failed attempts.");
        }

        User user = userRepo.findByUsername(username);

        if (user == null || !PasswordHasher.verify(password, user.getPassword())) {
            loginAttempts.put(username, loginAttempts.getOrDefault(username, 0) + 1);
            LoggerUtil.log("Failed login attempt for user: " + username);
            throw new RuntimeException("Invalid credentials.");
        }

        loginAttempts.put(username, 0);
        LoggerUtil.log("User logged in: " + username);

        return user;
    }

    public void register(String username, String password, String role) {
        String hashed = PasswordHasher.hash(password);

        User user = new User(0, username, hashed, role);
        userRepo.save(user);

        LoggerUtil.log("User registered: " + username);
    }
}