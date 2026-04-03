import model.User;
import model.Patient;
import repository.UserRepository;
import service.AuthService;
import service.PatientService;
import service.AuthorizationService;

import java.util.List;

public class TestRunner {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("=== RUNNING TESTS ===");

        // Clean slate (optional but recommended)
        resetUsers();

        testRegisterAndLogin();
        testInvalidLogin();
        testPasswordHashing();
        testDuplicateUser();
        testPatientCRUD();
        testAuthorization();

        System.out.println("\n=== RESULTS ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    // ---------------- HELPERS ----------------

    private static void assertTrue(boolean condition, String testName) {
        if (condition) {
            System.out.println("PASS: " + testName);
            passed++;
        } else {
            System.out.println("FAIL: " + testName);
            failed++;
        }
    }

    private static void assertThrows(Runnable fn, String testName) {
        try {
            fn.run();
            System.out.println("FAIL: " + testName);
            failed++;
        } catch (Exception e) {
            System.out.println("PASS: " + testName);
            passed++;
        }
    }

    private static void resetUsers() {
        try {
            UserRepository repo = new UserRepository();
            repo.deleteAll(); // you need to implement this
        } catch (Exception ignored) {}
    }

    // ---------------- TESTS ----------------

    // AUTH

    private static void testRegisterAndLogin() {
        AuthService auth = new AuthService();

        auth.register("testuser", "password123", "STAFF");
        User user = auth.login("testuser", "password123");

        assertTrue(user != null && user.getUsername().equals("testuser"),
                "Register + Login works");
    }

    private static void testInvalidLogin() {
        AuthService auth = new AuthService();

        assertThrows(() -> auth.login("fake", "wrong"),
                "Invalid login rejected");
    }

    private static void testPasswordHashing() {
        UserRepository repo = new UserRepository();
        AuthService auth = new AuthService();

        auth.register("hashuser", "pass123", "STAFF");

        User user = repo.findByUsername("hashuser");

        boolean isHashed = user.getPassword().startsWith("$2a$");

        assertTrue(isHashed, "Password is hashed (bcrypt)");
    }

    private static void testDuplicateUser() {
        AuthService auth = new AuthService();

        auth.register("dupuser", "123", "STAFF");

        assertThrows(() -> auth.register("dupuser", "123", "STAFF"),
                "Duplicate username rejected");
    }

    // PATIENT

    private static void testPatientCRUD() {
        PatientService service = new PatientService();

        service.addPatient("John", 30, "Flu", "tester");

        List<Patient> list = service.getAllPatients();

        boolean found = list.stream().anyMatch(p -> p.getName().equals("John"));

        assertTrue(found, "Patient added and retrieved");

        Patient p = list.get(0);

        service.updatePatient(p.getId(), "John Updated", 31, "Cold", "tester");

        Patient updated = service.getPatient(p.getId(), "tester");

        assertTrue(updated.getName().equals("John Updated"),
                "Patient update works");
    }

    // AUTHORIZATION

    private static void testAuthorization() {
        User admin = new User(1, "admin", "hash", "ADMIN");
        User staff = new User(2, "staff", "hash", "STAFF");

        // Admin should pass
        try {
            AuthorizationService.requireAdmin(admin);
            assertTrue(true, "Admin access allowed");
        } catch (Exception e) {
            assertTrue(false, "Admin access allowed");
        }

        // Staff should fail
        assertThrows(() -> AuthorizationService.requireAdmin(staff),
                "Staff blocked from admin actions");
    }
}