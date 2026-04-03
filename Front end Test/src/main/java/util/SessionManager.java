package util;

import config.SecurityConfig;
import model.User;

import java.time.LocalDateTime;

public class SessionManager {

    private static User currentUser;
    private static LocalDateTime lastActivity;

    public static void startSession(User user) {
        currentUser = user;
        lastActivity = LocalDateTime.now();
    }

    public static void endSession() {
        currentUser = null;
        lastActivity = null;
    }

    public static User getCurrentUser() {
        if (isSessionExpired()) {
            endSession();
            throw new RuntimeException("Session expired.");
        }
        updateActivity();
        return currentUser;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    private static boolean isSessionExpired() {
        if (lastActivity == null) return true;

        return lastActivity.plusMinutes(SecurityConfig.SESSION_TIMEOUT_MINUTES)
                .isBefore(LocalDateTime.now());
    }

    private static void updateActivity() {
        lastActivity = LocalDateTime.now();
    }
}