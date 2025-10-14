package dev.rinav.myapplication.utils

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test


class HelperTest {
    lateinit var helper: Helper

    @Before
    fun setup() {
        println("setting up test")
        helper = Helper()
    }

    @After
    fun teardown() {
        println("tearing down test...")
    }

    @Test
    fun isPalindrome_when_input_string_is_racecar_expected_result_true() {
        val result = helper.isPalindrome(input = "racecar")
        assertEquals(true, result)
    }
}