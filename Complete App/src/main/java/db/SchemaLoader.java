package db;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.Statement;

public class SchemaLoader {

    public static void loadFromFile(String filePath) {
        try (Connection conn = Database.connect();
             BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                // Skip empty lines and comments
                if (line.isEmpty() || line.startsWith("--")) continue;

                // Execute ONE statement per line
                try (Statement stmt = conn.createStatement()) {
                    stmt.execute(line);
                }
            }

            System.out.println("Seed data loaded.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}