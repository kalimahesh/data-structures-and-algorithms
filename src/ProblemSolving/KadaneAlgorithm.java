package ProblemSolving;

/**
 * Kadane's Algorithm - Maximum Subarray Sum
 * 
 * Problem: Find the contiguous subarray with the largest sum.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * 
 * Dynamic Programming Approach:
 * - Maintain current sum of elements
 * - If current sum becomes negative, reset it
 * - Track maximum sum seen so far
 */
public class KadaneAlgorithm {
    
    /**
     * Finds maximum sum of any contiguous subarray using Kadane's algorithm.
     * 
     * @param nums integer array
     * @return maximum subarray sum
     */
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];  // Sum of current subarray
        int maxSum = nums[0];      // Maximum sum found so far

        // Traverse array from second element
        for (int i = 1; i < nums.length; i++) {
            // If current sum is negative, start new subarray
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            // Update maximum sum if current sum is greater
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        KadaneAlgorithm algo = new KadaneAlgorithm();
        
        int[] test1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Max subarray sum: " + algo.maxSubArray(test1));  // 6 ([4,-1,2,1])
        
        int[] test2 = {5, -3, 5};
        System.out.println("Max subarray sum: " + algo.maxSubArray(test2));  // 7 ([5,-3,5])
    }
}