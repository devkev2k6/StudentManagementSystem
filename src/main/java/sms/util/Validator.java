package sms.util;

import sms.exception.InvalidDataException;

public class Validator {

    private Validator() {}   // utility class — no instantiation

    public static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidDataException(fieldName + " cannot be blank.");
        }
    }

    public static void requireValidEmail(String email) {
        if (email == null || !email.matches("^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-zA-Z]{2,}$")) {
            throw new InvalidDataException("Invalid email format: " + email);
        }
    }

    public static void requireValidPhone(String phone) {
        if (phone == null || !phone.matches("^[6-9]\\d{9}$")) {
            throw new InvalidDataException("Invalid Indian phone number: " + phone);
        }
    }

    public static void requireRange(double value, double min, double max, String fieldName) {
        if (value < min || value > max) {
            throw new InvalidDataException(
                    fieldName + " must be between " + min + " and " + max + ". Got: " + value);
        }
    }

    public static void requirePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new InvalidDataException(fieldName + " must be positive. Got: " + value);
        }
    }
}
