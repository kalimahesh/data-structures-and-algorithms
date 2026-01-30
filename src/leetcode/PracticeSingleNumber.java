package leetcode;

import java.util.HashMap;
import java.util.Map;

public class PracticeSingleNumber {
    public static int PracticeSingleNumber(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int i = 0; i < nums[i]; i++) {
            if (!map.containsKey(nums[i])) {
                map.put(nums[i], 1);
            } else {
                map.put(nums[i], map.get(nums[i]) + 1);
            }
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
                return entry.getKey();
            }
        }
   return 0;
    }

        public static void main (String[] args){
            PracticeSingleNumber(new int[]{4, 1, 2, 1, 2});
        }
    }


