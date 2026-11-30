package com.example.tailortwin.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.tailortwin.models.User;

/**
 * SessionManager handles persistent session caching, active login state,
 * and user role retrieval across app restarts.
 */
public class SessionManager {

    private static SessionManager instance;
    private final SharedPreferences prefs;

    private SessionManager(Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(Constants.PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized SessionManager getInstance(Context context) {
        if (instance == null) {
            instance = new SessionManager(context);
        }
        return instance;
    }

    /**
     * Saves user authentication session and role metadata.
     */
    public void saveUserSession(User user) {
        if (user == null) return;
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(Constants.KEY_IS_LOGGED_IN, true);
        editor.putString(Constants.KEY_USER_ID, user.getUid());
        editor.putString(Constants.KEY_USER_NAME, user.getFullName());
        editor.putString(Constants.KEY_USER_EMAIL, user.getEmail());
        editor.putString(Constants.KEY_USER_PHONE, user.getPhone());
        editor.putString(Constants.KEY_USER_ROLE, user.getRole());
        editor.apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(Constants.KEY_IS_LOGGED_IN, false);
    }

    public String getUserId() {
        return prefs.getString(Constants.KEY_USER_ID, "");
    }

    public String getUserName() {
        return prefs.getString(Constants.KEY_USER_NAME, "");
    }

    public String getUserEmail() {
        return prefs.getString(Constants.KEY_USER_EMAIL, "");
    }

    public String getUserPhone() {
        return prefs.getString(Constants.KEY_USER_PHONE, "");
    }

    public String getUserRole() {
        return prefs.getString(Constants.KEY_USER_ROLE, "");
    }

    public boolean isTailor() {
        return User.ROLE_TAILOR.equalsIgnoreCase(getUserRole());
    }

    public boolean isCustomer() {
        return User.ROLE_CUSTOMER.equalsIgnoreCase(getUserRole());
    }

    /**
     * Reconstructs cached User model from SharedPreferences.
     */
    public User getCurrentUser() {
        if (!isLoggedIn()) {
            return null;
        }
        User user = new User();
        user.setUid(getUserId());
        user.setFullName(getUserName());
        user.setEmail(getUserEmail());
        user.setPhone(getUserPhone());
        user.setRole(getUserRole());
        return user;
    }

    /**
     * Clears all session keys upon logout.
     */
    public void clearSession() {
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.apply();
    }
}
