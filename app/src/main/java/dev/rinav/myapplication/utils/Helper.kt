package dev.rinav.myapplication.utils

class Helper {

    // unsophisticated and basic version of palindrome
    fun isPalindrome(input: String): Boolean {
        var start = 0
        var end = input.length - 1
        var result = true

        while (start < end) {
            if (input[start] != input[end]) {
                result = false
                break
            }
            start++
            end--
        }
        return result
    }

    fun reverseString(input: String?): String {
        if (input == null) throw IllegalArgumentException("Input string cannot be null")

        val chars = input.toCharArray()
        var i = 0
        var j = input.length - 1

        while (i < j) {
            val temp = chars[i]
            chars[i] = chars[j]
            chars[j] = temp
            i++
            j--
        }
        return chars.joinToString("")
    }

    fun isValidPassword(input: String) = when {
        input.isBlank() -> "Password field is mandatory"
        input.length < 6 -> "Length of password should be greater than 6"
        input.length > 15 -> "Length of password should be less than 15"
        else -> "Valid"
    }
}