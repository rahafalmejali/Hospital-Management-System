package service;

import security.AESUtil;
import repository.AuditLogRepository;

public class SecurityService {

    private static final AuditLogRepository auditRepo = new AuditLogRepository();

    public static String encrypt(String data) {
        try {
            return AESUtil.encrypt(data);
        } catch (Exception e) {
            throw new RuntimeException("Encryption failed.");
        }
    }

    public static String decrypt(String data) {
        try {
            return AESUtil.decrypt(data);
        } catch (Exception e) {
            throw new RuntimeException("Decryption failed.");
        }
    }

    public static void logAction(String username, String action) {
        auditRepo.log(username, action);
    }
}