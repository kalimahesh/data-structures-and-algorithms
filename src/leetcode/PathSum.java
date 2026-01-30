package leetcode;

public class PathSum {


    public static boolean isTargetSumFound(TreeNode root, int targetSum) {

        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null) {
            return targetSum == root.val;
        }
        int remainingSum = targetSum - root.val;

        return  isTargetSumFound(root.left, remainingSum) || isTargetSumFound(root.right, remainingSum);

    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(4);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);
        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.right = new TreeNode(1);
        // Target sum
        int targetSum = 22;
        boolean isFound = isTargetSumFound(root, targetSum);
        System.out.println(isFound);
    }
}
