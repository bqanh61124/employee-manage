package com.intern.springboot.employee_management.utils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import com.intern.springboot.employee_management.model.Employee;

/**
 * Utility class for data validation
 */
public final class ValidationUtils {
    
    // Email regex pattern
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );
    
    // Phone regex pattern (allows digits, spaces, dashes, parentheses)
    private static final Pattern PHONE_PATTERN = Pattern.compile(
        "^[\\d\\s\\-\\(\\)\\+]+$"
    );
    
    /**
     * Validate Employee object
     * @param employee the employee to validate
     * @return list of validation errors (empty if valid)
     */
    public static List<String> validateEmployee(Employee employee) {
        List<String> errors = new ArrayList<>();
        
        if (employee == null) {
            errors.add("Employee object cannot be null");
            return errors;
        }
        
        // Validate name
        validateName(employee.getName(), errors);
        
        // Validate email
        validateEmail(employee.getEmail(), errors);
        
        // Validate phone number
        validatePhoneNumber(employee.getPhoneNumber(), errors);
        
        // Validate date of birth
        validateDateOfBirth(employee.getDob(), errors);
        
        return errors;
    }
    
    /**
     * Validate employee name
     * @param name the name to validate
     * @param errors list to add validation errors
     */
    private static void validateName(String name, List<String> errors) {
        if (name == null || name.trim().isEmpty()) {
            errors.add(Constants.ERROR_NAME_REQUIRED);
            return;
        }
        
        String trimmedName = name.trim();
        if (trimmedName.length() < Constants.MIN_NAME_LENGTH) {
            errors.add(Constants.ERROR_NAME_LENGTH);
        }
        
        if (trimmedName.length() > Constants.MAX_NAME_LENGTH) {
            errors.add(Constants.ERROR_NAME_LENGTH);
        }
    }
    
    /**
     * Validate employee email
     * @param email the email to validate
     * @param errors list to add validation errors
     */
    private static void validateEmail(String email, List<String> errors) {
        if (email == null || email.trim().isEmpty()) {
            errors.add(Constants.ERROR_EMAIL_REQUIRED);
            return;
        }
        
        String trimmedEmail = email.trim();
        if (trimmedEmail.length() > Constants.MAX_EMAIL_LENGTH) {
            errors.add(Constants.ERROR_EMAIL_LENGTH);
            return;
        }
        
        if (!EMAIL_PATTERN.matcher(trimmedEmail).matches()) {
            errors.add(Constants.ERROR_EMAIL_INVALID);
        }
    }
    
    /**
     * Validate employee phone number
     * @param phoneNumber the phone number to validate
     * @param errors list to add validation errors
     */
    private static void validatePhoneNumber(String phoneNumber, List<String> errors) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            // Phone number is optional, so no error
            return;
        }
        
        String trimmedPhone = phoneNumber.trim();
        if (trimmedPhone.length() > Constants.MAX_PHONE_LENGTH) {
            errors.add(Constants.ERROR_PHONE_LENGTH);
            return;
        }
        
        if (!PHONE_PATTERN.matcher(trimmedPhone).matches()) {
            errors.add("Phone number contains invalid characters");
        }
    }
    
    /**
     * Validate employee date of birth
     * @param dob the date of birth to validate
     * @param errors list to add validation errors
     */
    private static void validateDateOfBirth(LocalDate dob, List<String> errors) {
        if (dob == null) {
            errors.add(Constants.ERROR_DOB_REQUIRED);
            return;
        }
        
        LocalDate today = LocalDate.now();
        if (dob.isAfter(today)) {
            errors.add(Constants.ERROR_DOB_FUTURE);
        }
        
        // Check if employee is too old (over 100 years)
        if (dob.isBefore(today.minusYears(100))) {
            errors.add("Employee cannot be over 100 years old");
        }
    }
    
    /**
     * Check if email is valid format
     * @param email the email to check
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }
    
    /**
     * Check if phone number is valid format
     * @param phoneNumber the phone number to check
     * @return true if valid, false otherwise
     */
    public static boolean isValidPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return true; // Phone is optional
        }
        return PHONE_PATTERN.matcher(phoneNumber.trim()).matches();
    }
    
    /**
     * Sanitize input string (remove extra whitespace)
     * @param input the input string
     * @return sanitized string
     */
    public static String sanitizeString(String input) {
        if (input == null) {
            return null;
        }
        return input.trim();
    }
    
    private ValidationUtils() {
        // Prevent instantiation
    }
}
