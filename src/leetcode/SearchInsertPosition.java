package leetcode;

import java.util.HashMap;
import java.util.Map;

public class SearchInsertPosition {

    static int getIndex(int[] nums, int target) {
        int size = nums.length;
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int i = 0; i < size; i++) {
            map.put(nums[i], i);
            if (nums[i] == target) {
                return i;
            }
        }

        // target not found return ordered index

        int i = 0;
        int targetNum = target - 1;

        while (i < size) {

            if(targetNum == 0){
                return 0;
            }

            Integer indexValue = map.get(targetNum);
            if (indexValue != null) {
                return indexValue + 1;
            }
            i++;
            targetNum = targetNum - 1;
        }


        return targetNum; //
    }

    public static void main(String[] args) {
        int[] input = {1, 3, 5, 6};
        int target = 6;
        int indexOutput = getIndex(input, target);
        System.out.println(indexOutput);
    }
}
