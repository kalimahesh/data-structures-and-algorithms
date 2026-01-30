package leetcode;

public class BinarySearch {
    public static int searchInsert(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) return mid;
            else if (target < nums[mid]) end = mid - 1;
            else start = mid + 1;
        }

        return start;
    }

    public static void main(String[] args) {
        int[] input = {-1, 0, 1, 2};
        int output = searchInsert(input, 1);
        System.out.println(output);
    }
}
