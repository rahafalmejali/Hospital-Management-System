package util;

import security.AESUtil;

public class EncryptionUtil {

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
}