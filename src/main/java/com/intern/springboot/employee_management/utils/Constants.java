package com.intern.springboot.employee_management.utils;

/**
 * Application-wide constants
 */
public final class Constants {

    // Database related constants
    public static final String DATABASE_NAME = "empmanage";
    public static final String EMPLOYEES_TABLE = "employees";

    // Validation constants
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 100;
    public static final int MAX_EMAIL_LENGTH = 100;
    public static final int MAX_PHONE_LENGTH = 10;

    // Date format constants
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    // Error messages
    public static final String ERROR_NAME_REQUIRED = "Name is required";
    public static final String ERROR_NAME_LENGTH = "Name must be between " + MIN_NAME_LENGTH + " and " + MAX_NAME_LENGTH + " characters";
    public static final String ERROR_EMAIL_REQUIRED = "Email is required";
    public static final String ERROR_EMAIL_INVALID = "Email format is invalid";
    public static final String ERROR_EMAIL_LENGTH = "Email must not exceed " + MAX_EMAIL_LENGTH + " characters";
    public static final String ERROR_PHONE_LENGTH = "Phone number must not exceed " + MAX_PHONE_LENGTH + " characters";
    public static final String ERROR_DOB_REQUIRED = "Date of birth is required";
    public static final String ERROR_DOB_FUTURE = "Date of birth cannot be in the future";

    // Success messages
    public static final String SUCCESS_EMPLOYEE_ADDED = "Employee added successfully";
    public static final String SUCCESS_EMPLOYEE_UPDATED = "Employee updated successfully";
    public static final String SUCCESS_EMPLOYEE_DELETED = "Employee deleted successfully";

    // Pagination constants
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 100;

    // File upload constants
    public static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB
    public static final String[] ALLOWED_FILE_TYPES = {".jpg", ".jpeg", ".png", ".pdf"};

    private Constants() {
        // Prevent instantiation
    }
}
