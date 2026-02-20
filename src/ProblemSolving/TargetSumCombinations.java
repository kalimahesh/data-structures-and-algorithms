package ProblemSolving;

import java.util.ArrayList;
import java.util.List;

public class TargetSumCombinations {


    static List<List<Integer>> targetSumComb(int[] nums, int target) {
        List<Integer> cur = new ArrayList();
        List<List<Integer>> result = new ArrayList<>();

        makeCombinations(nums, target, cur, result, 0);

        return result;
    }

    private static void makeCombinations(int[] nums, int target, List<Integer> cur, List<List<Integer>> result, int index) {

        if (target == 0) {
            result.add(new ArrayList<>(cur)); // valid combination add to result list
            return;
        }

        if (index >= nums.length || target < 0) {
            return;
        }

        cur.add(nums[index]);  // include current index
        // Recur with the same index

        makeCombinations(nums, target - nums[index], cur, result, index);
        // Remove the current element from the combination
        cur.remove(cur.size() - 1);
        makeCombinations(nums, target, cur, result, index + 1);


    }


    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int target = 5;

        List<List<Integer>> res = targetSumComb(arr, target);

        for (List<Integer> v : res) {
            for (int i : v) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
