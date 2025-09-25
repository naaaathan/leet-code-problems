/**
 * Problem: Majority Element
 * Difficulty: Easy
 * URL: https://leetcode.com/problems/majority-element/
 * 
 * Description:
 * Given an array nums of size n, return the majority element.
 * The majority element is the element that appears more than ⌊n / 2⌋ times.
 * You may assume that the majority element always exists in the array.
 * 
 * Approach:
 * Create a Map which contains the key the number of the array and the value which is the number of ocurrences of thhis number in the array
 * We start the map with each entry associated with 0. And then we go through the entries of the Map and save the major number of ocurrences
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    fun majorityElement(nums: IntArray): Int {

        val numberRecurrence : MutableMap<Int,Int> = nums.toHashSet().associateWith { 0 }.toMutableMap()

        for (num in nums){
            numberRecurrence.put(num, numberRecurrence.get(num)!! + 1)
        }

        var maxKey : Int? = null
        var maxValue = Int.MIN_VALUE

        for((k,v) in numberRecurrence){
            if(v > maxValue){
                maxValue = v
                maxKey = k
            }
        }

        return maxKey!!
    }
}

fun main() {
    val solution = Solution()
    
    // Test cases
    println(solution.majorityElement(intArrayOf(3, 2, 3))) // Expected: 3
    println(solution.majorityElement(intArrayOf(2, 2, 1, 1, 1, 2, 2))) // Expected: 2
}