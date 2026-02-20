package leetcode;

/**
 * LeetCode 1: Two Sum
 * 
 * Problem: Given an array of integers, return indices of two numbers that add up to target.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1) - in this simple approach
 * 
 * Note: This solution is O(n²). Better approach uses HashMap for O(n) time.
 */
public class TwoSum {

    /**
     * Finds two numbers that sum to target.
     * Simple approach checking consecutive pairs.
     * 
     * @param nums integer array
     * @param target the target sum
     * @return array containing indices of two numbers
     */
    public static int[] twoSum(int[] nums, int target) {
        int length = nums.length;
        int[] out = new int[2];
        
        int i = 0;
        while (i < length - 1) {
            if (nums[i] + nums[i + 1] == target) {
                out[0] = i;
                out[1] = i + 1;
                System.out.println("i= " + i + " j=" + (i + 1));
                return out;
            }
            i++;
        }
        return out;
    }

    public static void main(String[] args) {
        int[] nums = {1, 7, 2, 15};
        int target = 9;
        int[] result = twoSum(nums, target);
        System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");
    }
}
