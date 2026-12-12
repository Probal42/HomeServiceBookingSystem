
package com.homeservice.homeservicebookingsystem.util;

public class ValidationUtil {

    // Check whether a string is empty
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    // Validate phone number
    public static boolean isValidPhone(String phone) {

        if (isEmpty(phone)) {
            return false;
        }

        return phone.matches("01[3-9]\\d{8}");
    }

    // Validate password length
    public static boolean isValidPassword(String password) {

        return password != null && password.length() >= 8;
    }

    // Validate positive ID
    public static boolean isValidId(int id) {
        return id > 0;
    }

}
