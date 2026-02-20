package ProblemSolving;

public class CircularMaxSum {
    public static int maxSubarraySumCircular(int[] nums) {

        int minSum = nums[0];
        int maxSum = nums[0];
        int totalSum = 0;
        int curMinSubArray = 0;
        int curMaxSubArray = 0;
        int n = nums.length;

        int length = nums.length;

        for(int i = 0 ; i< n;i++){

            // kadane's get max sub array
            curMaxSubArray   =  Math.max( nums[i],nums[i]+curMaxSubArray);
            maxSum =  Math.max(curMaxSubArray,maxSum);

            // kadane's get min sub array
            curMinSubArray   =  Math.min( nums[i],nums[i]+curMinSubArray);
            minSum =  Math.min(minSum,curMinSubArray);

            totalSum = totalSum + nums[i];

        }

        if(minSum == totalSum){
            return maxSum;

        }

        return Math.max(maxSum,totalSum - minSum);
    }
    public static void main(String[] args) {
        int[] arr = {8, -8, 9, -9, 10, -11, 12};
        System.out.println(maxSubarraySumCircular(arr));
    }
}
