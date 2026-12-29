class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val map = mutableMapOf<Int, Int>()

        for (i in nums.indices) {
            val rest = target - nums[i]

            if (map.containsKey(rest)) {
                return intArrayOf(map[rest]!!, i)
            }

            map[nums[i]] = i
        }

        return intArrayOf()
    }
}
