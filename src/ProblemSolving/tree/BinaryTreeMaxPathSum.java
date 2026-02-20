package ProblemSolving.tree;

public class BinaryTreeMaxPathSum {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int maxSum = Integer.MIN_VALUE;

    public static int maxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    private static int dfs(TreeNode node) {
        if (node == null) {
            System.out.println("dfs(null) -> return 0");
            return 0;
        }

        System.out.println("\nEntering dfs(" + node.val + ")");

        int left = Math.max(0, dfs(node.left));
        int right = Math.max(0, dfs(node.right));

        int currentPath = left + node.val + right;
        maxSum = Math.max(maxSum, currentPath);

        System.out.println(
                "Node: " + node.val +
                        ", left: " + left +
                        ", right: " + right +
                        ", currentPath: " + currentPath +
                        ", maxSum: " + maxSum
        );

        int returnValue = node.val + Math.max(left, right);
        System.out.println("Returning from dfs(" + node.val + ") -> " + returnValue);

        return returnValue;
    }

    public static void main(String[] args) {
        /*
                -10
                /  \
               9   20
                  /  \
                 15   7
        */

        TreeNode root = new TreeNode(-10);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        int result = maxPathSum(root);
        System.out.println("\nFinal Maximum Path Sum = " + result);
    }
}
