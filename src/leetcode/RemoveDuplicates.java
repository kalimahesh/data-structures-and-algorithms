package leetcode;

/**
 * LeetCode 26: Remove Duplicates from Sorted Array
 * 
 * Problem: Remove duplicates from a sorted array in-place.
 * Return the number of unique elements k, and the first k elements should be unique.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * 
 * Technique: Two-pointer approach
 */
public class RemoveDuplicates {

    /**
     * Removes duplicates from sorted array in-place using two pointers.
     * 
     * @param nums sorted integer array
     * @return number of unique elements
     */
    int getDuplicatesCount(int[] nums) {
        int j = 1;  // Pointer to place next unique element
        
        for (int i = 1; i < nums.length; i++) {
            // If current element is different from previous
            if (nums[i] != nums[i - 1]) {
                nums[j] = nums[i];
                j++;
            }
        }
        return j;  // Return count of unique elements
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 2, 3, 4, 4, 5};
        RemoveDuplicates removeDuplicates = new RemoveDuplicates();
        int uniqueCount = removeDuplicates.getDuplicatesCount(nums);

        System.out.println("Number of unique elements: " + uniqueCount);
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < uniqueCount; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}
