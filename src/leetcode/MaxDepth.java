package leetcode;


public class MaxDepth {


    public static int maxDepth(TreeNode root) {
        // Base case: If the tree is empty, return 0
        if (root == null) {
            return 0;
        }
        // Recursively find the depth of the left and right subtrees
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        // The depth of the current tree is the maximum of the two subtrees + 1
        return Math.max(leftDepth, rightDepth) + 1;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);                   // Root node
        root.left = new TreeNode(2);                       // Left child of root
        root.right = new TreeNode(3);                      // Right child of root
        root.left.left = new TreeNode(4);                  // Left child of node 2
        root.left.right = new TreeNode(5);                 // Right child of node 2

        int output =  maxDepth(root);
        System.out.println(output);
    }
}
