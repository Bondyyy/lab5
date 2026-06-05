package vn.edu.uit.lab5.util;

public final class ValidationUtil {
    private ValidationUtil() {
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean hasMaxLength(String value, int maxLength) {
        return value == null || value.trim().length() <= maxLength;
    }

    public static boolean hasExactLength(String value, int length) {
        return value != null && value.trim().length() == length;
    }

    public static long parseNonNegativeLong(String value, String fieldName) {
        try {
            long number = Long.parseLong(value.trim());
            if (number < 0) {
                throw new IllegalArgumentException(fieldName + " phải >= 0");
            }
            return number;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " phải là số nguyên");
        }
    }

    public static int parsePositiveInt(String value, String fieldName) {
        try {
            int number = Integer.parseInt(value.trim());
            if (number <= 0) {
                throw new IllegalArgumentException(fieldName + " phải > 0");
            }
            return number;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " phải là số nguyên");
        }
    }
}
