package com.example.tailortwin.utils;

/**
 * Global Constants for TailorTwin application.
 */
public final class Constants {

    private Constants() {
        // Prevent instantiation
    }

    // SharedPreferences Keys
    public static final String PREF_NAME = "TailorTwinPrefs";
    public static final String KEY_IS_LOGGED_IN = "is_logged_in";
    public static final String KEY_USER_ID = "user_id";
    public static final String KEY_USER_NAME = "user_name";
    public static final String KEY_USER_EMAIL = "user_email";
    public static final String KEY_USER_PHONE = "user_phone";
    public static final String KEY_USER_ROLE = "user_role";

    // Firestore Collections
    public static final String COLLECTION_USERS = "users";
    public static final String COLLECTION_ORDERS = "orders";
    public static final String COLLECTION_MEASUREMENTS = "measurements";

    // Intent Extras
    public static final String EXTRA_USER_ID = "extra_user_id";
    public static final String EXTRA_ROLE = "extra_role";
    public static final String EXTRA_ORDER_ID = "extra_order_id";

    // Validation
    public static final int MIN_PASSWORD_LENGTH = 6;
    public static final int PHONE_NUMBER_LENGTH = 10;

    // Backend Integration URL placeholder (FastAPI)
    public static final String FASTAPI_BASE_URL = "http://10.0.2.2:8000";
}
