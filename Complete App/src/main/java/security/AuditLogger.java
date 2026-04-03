package security;

import repository.AuditLogRepository;
import config.SecurityConfig;

public class AuditLogger {

    private static final AuditLogRepository repo = new AuditLogRepository();

    public static void log(String username, String action) {
        if (!SecurityConfig.ENABLE_AUDIT_LOG) return;

        try {
            repo.log(username, action);
        } catch (Exception e) {
            System.out.println("Audit logging failed.");
        }
    }
}