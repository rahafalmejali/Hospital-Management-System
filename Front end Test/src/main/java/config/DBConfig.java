package config;

public class DBConfig {

    public static final String DB_URL =
            AppConfig.get("db.url") != null
                    ? AppConfig.get("db.url")
                    : "jdbc:sqlite:database/hospital.db";

    public static final String DRIVER = "org.sqlite.JDBC";

    private DBConfig() {
        // prevent instantiation
    }
}