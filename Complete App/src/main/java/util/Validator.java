package util;

import config.SecurityConfig;

public class Validator {

    public static boolean isValidName(String name) {
        return name != null &&
               name.matches("[A-Za-z ]{2,50}") &&
               name.length() <= SecurityConfig.MAX_INPUT_LENGTH;
    }

    public static boolean isValidAge(int age) {
        return age > 0 && age < 120;
    }

    public static boolean isValidUsername(String username) {
        return username != null &&
               username.matches("[A-Za-z0-9_]{4,20}");
    }

    public static boolean isValidPassword(String password) {
        return password != null &&
               password.length() >= 6 &&
               password.length() <= 50;
    }

    public static boolean isSafeText(String input) {
        return input != null &&
               input.length() <= SecurityConfig.MAX_INPUT_LENGTH;
    }
}