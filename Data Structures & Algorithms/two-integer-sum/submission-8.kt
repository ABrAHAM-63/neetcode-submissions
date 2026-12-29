class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        for (num in nums) {
            val rest: Int = target - num

            if (nums.contains(rest)) {
                if (rest == num) {
                    val indices = nums.indices.filter { nums[it] == rest }

                    if (indices.size >= 2) {
                        return intArrayOf(indices[0], indices[1])
                    } else {
                        continue
                    }
                }

                val result = intArrayOf(nums.indexOf(num), nums.indexOf(rest))
                return result
            }
        }

        return intArrayOf()
    }
}
