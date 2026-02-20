package ProblemSolving;

/**
 * LeetCode 26: Remove Duplicates from Sorted Array
 * 
 * Problem: Remove duplicates from a sorted array in-place.
 * Return the number of unique elements.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class RemoveDuplicatesFromSortedArray {

    /**
     * Removes duplicates from a sorted array in-place.
     * Uses two-pointer technique to track unique elements.
     * 
     * @param nums sorted integer array
     * @return count of unique elements
     */
    public static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int left = 0;  // Pointer to place unique elements
        
        for (int right = 1; right < nums.length; right++) {
            if (nums[right] != nums[left]) {
                left++;
                nums[left] = nums[right];
            }
        }
        
        return left + 1;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 2, 3, 4, 4, 5};
        int uniqueCount = removeDuplicates(nums);
        
        System.out.println("Number of unique elements: " + uniqueCount);
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < uniqueCount; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}
