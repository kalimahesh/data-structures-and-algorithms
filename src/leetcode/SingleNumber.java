package leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 136: Single Number
 * 
 * Problem: Given a non-empty array where every element appears twice except one.
 * Find the single element that appears only once.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 * 
 * Optimal Approach: Use XOR - O(1) space, O(n) time
 * XOR properties: a ^ a = 0, a ^ 0 = a, XOR is commutative
 */
public class SingleNumber {

    /**
     * Finds the single number using HashMap approach.
     * 
     * @param nums integer array where all elements appear twice except one
     * @return the single element
     */
    public static int singleNumber(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        // Count occurrences of each number
        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i])) {
                map.put(nums[i], 1);
            } else {
                map.put(nums[i], map.get(nums[i]) + 1);
            }
        }

        // Find number with count 1
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int result = singleNumber(new int[]{4, 1, 2, 1, 2});
        System.out.println("Single number: " + result);
    }
}
