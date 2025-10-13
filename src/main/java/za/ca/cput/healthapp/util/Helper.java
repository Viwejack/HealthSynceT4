package za.ca.cput.healthapp.util;

import java.util.regex.Pattern;

public class Helper {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public static boolean isNullOrEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static boolean isPositiveNumber(double v) {
        return !Double.isNaN(v) && v >= 0;
    }

    public static boolean isPositiveInt(int v) {
        return v >= 0;
    }

    public static boolean isValidEmail(String email) {
        if (isNullOrEmpty(email)) return false;
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isPasswordHashValid(String passwordHash) {
        return !isNullOrEmpty(passwordHash);
    }
}
