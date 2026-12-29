class Solution {
    fun isAnagram(s: String, t: String): Boolean {
    val charArrayOne: CharArray = s.toCharArray()
    val charArrayTwo: CharArray = t.toCharArray()

    charArrayOne.sort()
    charArrayTwo.sort()

    return charArrayOne.contentEquals(charArrayTwo)
}
}
