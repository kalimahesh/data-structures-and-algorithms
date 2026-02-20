package leetcode;

/**
 * LeetCode 35: Search Insert Position
 * 
 * Problem: Given a sorted array and a target value, return the index if found.
 * If not found, return the index where it would be if it were inserted in order.
 * 
 * Time Complexity: O(log n) - Binary Search
 * Space Complexity: O(1)
 */
public class BinarySearch {
    
    /**
     * Performs binary search on sorted array.
     * Returns index of target or position to insert.
     * 
     * @param nums sorted integer array
     * @param target value to search for
     * @return index of target or insert position
     */
    public static int searchInsert(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (target < nums[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }

    public static void main(String[] args) {
        int[] input = {-1, 0, 1, 2};
        int output = searchInsert(input, 1);
        System.out.println("Index: " + output);
    }
}
