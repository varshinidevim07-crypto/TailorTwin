package com.example.tailortwin.models;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * User model representing an authenticated user (Customer or Tailor) in TailorTwin.
 * Synchronized with Cloud Firestore collection "users".
 */
public class User implements Serializable {

    public static final String ROLE_CUSTOMER = "customer";
    public static final String ROLE_TAILOR = "tailor";

    private String uid;
    private String fullName;
    private String email;
    private String phone;
    private String role;
    private long createdAt;
    private long updatedAt;

    public User() {
        // Default constructor required for Firebase Firestore deserialization
    }

    public User(String uid, String fullName, String email, String phone, String role) {
        this.uid = uid;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.role = role;
        long now = System.currentTimeMillis();
        this.createdAt = now;
        this.updatedAt = now;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isTailor() {
        return ROLE_TAILOR.equalsIgnoreCase(this.role);
    }

    public boolean isCustomer() {
        return ROLE_CUSTOMER.equalsIgnoreCase(this.role);
    }

    /**
     * Converts User object to a Map for Firestore write operations.
     */
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("uid", uid);
        map.put("fullName", fullName);
        map.put("email", email);
        map.put("phone", phone);
        map.put("role", role);
        map.put("createdAt", createdAt);
        map.put("updatedAt", updatedAt);
        return map;
    }
}
