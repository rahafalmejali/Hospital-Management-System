package db;

import config.DBConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    static {
        try {
            Class.forName(DBConfig.DRIVER);
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found.");
        }
    }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(DBConfig.DB_URL);
    }
}