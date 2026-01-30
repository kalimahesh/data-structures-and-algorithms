package leetcode;

public class PrefixSum {
    int[] nums;
    int[] PrefixNums;

    public PrefixSum(int[] nums) {
        this.nums = nums;
        this.PrefixNums = new int[nums.length];
        int currentSum = 0;

        for (int i = 0; i <nums.length; i++) {
            currentSum = nums[i] + currentSum;
            PrefixNums[i] = currentSum;
        }
    }

    public int sumRange(int left, int right) {
        if (left == 0) {
            return PrefixNums[right];
        } else {
            return PrefixNums[right] - PrefixNums[left - 1];
        }
    }

    public static void main(String[] args) {
        int[] nums={-2,0,3,-5,2,-1};
        PrefixSum obj = new PrefixSum(nums);
        System.out.println(obj.sumRange(0,2));
    }
}

