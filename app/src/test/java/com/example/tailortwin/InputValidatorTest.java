package com.example.tailortwin;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.tailortwin.utils.InputValidator;

import org.junit.Test;

/**
 * Unit tests for InputValidator form validation routines.
 */
public class InputValidatorTest {

    @Test
    public void testIsNotEmpty() {
        assertTrue(InputValidator.isNotEmpty("Hello"));
        assertTrue(InputValidator.isNotEmpty("   Valid Text   "));
        assertFalse(InputValidator.isNotEmpty(""));
        assertFalse(InputValidator.isNotEmpty("   "));
        assertFalse(InputValidator.isNotEmpty(null));
    }

    @Test
    public void testIsValidEmail() {
        assertTrue(InputValidator.isValidEmail("user@example.com"));
        assertTrue(InputValidator.isValidEmail("tailor.pro@tailortwin.co.in"));
        assertTrue(InputValidator.isValidEmail("customer_123@gmail.com"));
        assertFalse(InputValidator.isValidEmail("invalid-email"));
        assertFalse(InputValidator.isValidEmail("user@"));
        assertFalse(InputValidator.isValidEmail("@example.com"));
        assertFalse(InputValidator.isValidEmail(""));
        assertFalse(InputValidator.isValidEmail(null));
    }

    @Test
    public void testIsValidPassword() {
        assertTrue(InputValidator.isValidPassword("secret123"));
        assertTrue(InputValidator.isValidPassword("123456"));
        assertFalse(InputValidator.isValidPassword("12345"));
        assertFalse(InputValidator.isValidPassword(""));
        assertFalse(InputValidator.isValidPassword(null));
    }

    @Test
    public void testDoPasswordsMatch() {
        assertTrue(InputValidator.doPasswordsMatch("pass123", "pass123"));
        assertFalse(InputValidator.doPasswordsMatch("pass123", "pass456"));
        assertFalse(InputValidator.doPasswordsMatch("pass123", ""));
        assertFalse(InputValidator.doPasswordsMatch(null, "pass123"));
    }

    @Test
    public void testIsValidPhone() {
        assertTrue(InputValidator.isValidPhone("9876543210"));
        assertTrue(InputValidator.isValidPhone("+91 9876543210"));
        assertTrue(InputValidator.isValidPhone("(987) 654-3210"));
        assertFalse(InputValidator.isValidPhone("12345"));
        assertFalse(InputValidator.isValidPhone(""));
        assertFalse(InputValidator.isValidPhone(null));
    }

    @Test
    public void testIsValidRole() {
        assertTrue(InputValidator.isValidRole("customer"));
        assertTrue(InputValidator.isValidRole("CUSTOMER"));
        assertTrue(InputValidator.isValidRole("tailor"));
        assertTrue(InputValidator.isValidRole("TAILOR"));
        assertFalse(InputValidator.isValidRole("admin"));
        assertFalse(InputValidator.isValidRole(""));
        assertFalse(InputValidator.isValidRole(null));
    }
}
