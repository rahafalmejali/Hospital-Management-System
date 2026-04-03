package app;

public class RouteGuard {

    public static boolean checkAuth() {
        if (!AppState.isLoggedIn()) {
            SceneManager.switchToLogin();
            return false;
        }
        return true;
    }

    public static boolean checkRole(String requiredRole) {
        if (!AppState.isLoggedIn()) {
            SceneManager.switchToLogin();
            return false;
        }

        String role = AppState.getCurrentUser().getRole();

        if (!role.equals(requiredRole)) {
            System.out.println("Access Denied");
            return false;
        }

        return true;
    }
}