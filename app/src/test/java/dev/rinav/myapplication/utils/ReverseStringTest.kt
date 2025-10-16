package dev.rinav.myapplication.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test

class ReverseStringTest {

    lateinit var helper: Helper

    @Before
    fun setup() {
        helper = Helper()
    }

    @Test
    fun testReverseString_when_input_is_null_expected_Exception() {
        val exception = assertThrows(IllegalArgumentException::class.java) {
            helper.reverseString(null)
        }
        assertEquals("Input string cannot be null", exception.message)
    }

    @Test
    fun testReverseString_when_input_empty_expected_empty_string() {
        val result = helper.reverseString("")
        assertEquals("", result)
    }

    @Test
    fun testReverseString_when_input_single_char_expected_same_character() {
        val result = helper.reverseString("R")
        assertEquals("R", result)
    }

    @Test
    fun testReverseString_when_input_linux_expected_reversed_string() {
        val result = helper.reverseString("linux")
        assertEquals("xunil", result)
    }
}