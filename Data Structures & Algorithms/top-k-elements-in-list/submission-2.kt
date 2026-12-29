class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
      val resultMap = mutableMapOf<Int, Int>()

for (num in nums) {
    resultMap[num] = resultMap.getOrDefault(num, 0) + 1
}

val result = resultMap.entries
    .sortedByDescending { it.value }
    .take(k)
    .map { it.key }
    .toIntArray()

return result


}
}
