class Solution {
    fun isPalindrome(s: String): Boolean {
        var clean = s.replace(Regex("[^A-Za-z0-9]"), "")
        clean = clean.lowercase()
        var checkOne : CharArray = clean.toCharArray()
        var checkTwo = checkOne.reversedArray()
        return checkOne.contentEquals(checkTwo)

    }
}
