package dev.rinav.myapplication.utils

import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class ParameterizedHelperTest(
    val inputString: String,
    val expectedResult: Boolean
) {

    @Test
    fun isPalindromeTest() {
        val helper = Helper()
        val result = helper.isPalindrome(input = inputString)
        assertEquals(expectedResult, result)
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index} {0} is palindrome - {1}")
        fun data(): List<Array<Any>> {
            return listOf(
                arrayOf("racecar", true),
                arrayOf("level", true),
                arrayOf("hello", false),
                arrayOf("a", true),
                arrayOf("", true),
                arrayOf("Racecar", false),
            )
        }
    }
}