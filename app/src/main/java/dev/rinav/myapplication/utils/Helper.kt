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
}