package leetcode;

public class InsertPosition {
    public static int insertPosition(int[] nums) {
        nums = new int[]{1, 3, 5, 6};
        int target = 7;
        int n = nums.length; //4

        for (int i = 0; i < n; i++) {
            if (nums[i] == target) {
                return i;
            } else if ((i < n - 1) && (nums[i + 1] > target)) {
                return i + 1;
            }
        }
        return 0;


//        int start = 0;
//        int end = nums.length - 1;
//        while (start <= end) {
//            int mid = start + (end - start) / 2;
//            if (nums[mid] == target) {
//                return mid;
//            } else if (target <= nums[mid]) {
//                end = mid - 1;
//            } else start = mid + 1;
//        }
//        return start;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 5, 6};

        insertPosition(nums);
    }

}

