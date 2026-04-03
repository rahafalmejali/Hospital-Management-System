package db;

import java.sql.Connection;
import java.sql.Statement;

public class DBInitializer {

    public static void init() {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement()) {
            // USERS TABLE
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT UNIQUE NOT NULL,
                    password TEXT NOT NULL,
                    role TEXT NOT NULL
                );
            """);

            // PATIENTS TABLE
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS patients (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    age INTEGER NOT NULL,
                    encryptedData TEXT NOT NULL
                );
            """);

            // APPOINTMENTS TABLE
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS appointments (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patientId INTEGER NOT NULL,
                    date TEXT NOT NULL,
                    time TEXT NOT NULL,
                    FOREIGN KEY(patientId) REFERENCES patients(id)
                );
            """);

            // MEDICAL RECORDS TABLE
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS medical_records (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patientId INTEGER NOT NULL,
                    diagnosis TEXT,
                    treatment TEXT,
                    createdAt TEXT,
                    FOREIGN KEY(patientId) REFERENCES patients(id)
                );
            """);

            // AUDIT LOG TABLE (for security tracking)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS audit_logs (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT,
                    action TEXT,
                    timestamp TEXT
                );
            """);

stmt.execute("INSERT OR IGNORE INTO users (username, password, role) VALUES ('admin', '" + security.PasswordHasher.hash("admin123") + "', 'ADMIN')");

            System.out.println("Database initialized successfully.");

            // ===== ADD THIS LINE =====
            // SchemaLoader.loadFromFile("database/seed.sql");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}