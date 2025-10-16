package dev.rinav.myapplication.utils

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class PasswordTest {
    lateinit var helper: Helper

    @Before
    fun setup() {
        helper = Helper()
    }

    @Test
    fun validate_password_blank_password_expected_validation_error_message() {
        val result = helper.isValidPassword("    ")
        assertEquals("Password field is mandatory", result)
    }

    @Test
    fun validate_password_3char_password_expected_validation_error_message() {
        val result = helper.isValidPassword("123")
        assertEquals("Length of password should be greater than 6", result)
    }

    @Test
    fun validate_password_16char_password_expected_validation_error_message() {
        val result = helper.isValidPassword("3".repeat(16))
        assertEquals("Length of password should be less than 15", result)

    }

    @Test
    fun validate_password_valid_password_expected_validation_message() {
        val result = helper.isValidPassword("12345678")
        assertEquals("Valid", result)
    }
}