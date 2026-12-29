class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        var resultMap : HashMap<String,MutableList<String>> = HashMap()
        for(str in strs)
        {
        val key = str.toCharArray().apply { sort() }.concatToString()
        resultMap.getOrPut(key){
            mutableListOf()
        }.add(str)
        }
       
        return resultMap.values.toList()
       
    }
}
