package util;

import config.SecurityConfig;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerUtil {

    private static final String LOG_FILE = "logs/error.log";

    public static void log(String message) {
        if (!SecurityConfig.ENABLE_AUDIT_LOG) return;

        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write(LocalDateTime.now() + " - " + message + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}