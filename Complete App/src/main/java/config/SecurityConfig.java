package config;

public class SecurityConfig {

    // Authentication
    public static final int MAX_LOGIN_ATTEMPTS =
            AppConfig.getInt("security.maxLoginAttempts", 5);

    public static final int SESSION_TIMEOUT_MINUTES =
            AppConfig.getInt("security.sessionTimeout", 30);

    // Encryption
    public static final String AES_ALGORITHM = "AES";
    public static final String AES_TRANSFORMATION = "AES";

    // IMPORTANT: Replace in production
    public static final String AES_SECRET_KEY =
            AppConfig.get("security.aesKey") != null
                    ? AppConfig.get("security.aesKey")
                    : "1234567890123456";

    // Password hashing
    public static final int BCRYPT_ROUNDS =
            AppConfig.getInt("security.bcryptRounds", 12);

    // Logging
    public static final boolean ENABLE_AUDIT_LOG =
            Boolean.parseBoolean(
                    AppConfig.get("security.auditLogEnabled") != null
                            ? AppConfig.get("security.auditLogEnabled")
                            : "true"
            );

    // Input validation
    public static final int MAX_INPUT_LENGTH = 255;

    private SecurityConfig() {
        // prevent instantiation
    }
}