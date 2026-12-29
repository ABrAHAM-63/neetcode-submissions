class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val set: Set<Int> = nums.toSet() 
        return set.size != nums.size

    }
}
