package util;

import java.util.regex.Pattern;

public class Validation {

    // Phone Number: 11 digits, starts with 013-019
    public static boolean isValidPhone(String phone) {
        return Pattern.matches("^01[3-9]\\d{8}$", phone);
    }

    // Account Number: AMB-12345
    public static boolean isValidAccountNumber(String accountNumber) {
        return Pattern.matches("^AMB-\\d{5}$", accountNumber);
    }

    // Account Holder Name: Uppercase letters and spaces only (2-50 chars)
    public static boolean isValidName(String name) {
        return Pattern.matches("^[A-Z ]{2,50}$", name);
    }

    // Branch Name: Letters and spaces only
    public static boolean isValidBranch(String branch) {
        return Pattern.matches("^[A-Za-z ]+$", branch);
    }

    // Positive Amount Validation
    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}