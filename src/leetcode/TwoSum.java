package leetcode;

public class TwoSum {

    public static  int[] twoSum(int[] nums, int target) {

        int length = nums.length;
        int[] out = new int[2];
        int i=0;
        while(i<length){
            if(nums[i]+nums[i+1]==target){
                out[0]  = i;
                out[1] = i+1;
                int j = i+1;
                System.out.println("i= "+i+" j="+j);
            return out;
            }else{
                i++;
            }
        }
        return out;
    }

    public static void main(String[] args) {
       int[] nums = {1,7,2,15};
       int  target = 9;
        twoSum(nums,target);
    }

}
