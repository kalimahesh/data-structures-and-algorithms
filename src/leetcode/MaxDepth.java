package leetcode;

/**
 * LeetCode 104: Maximum Depth of Binary Tree
 * 
 * Problem: Given a binary tree, find its maximum depth.
 * Maximum depth is the longest path from root to leaf node.
 * 
 * Time Complexity: O(n) - visit each node once
 * Space Complexity: O(h) - h is height, worst case O(n) for skewed tree
 */
public class MaxDepth {

    /**
     * Finds maximum depth of binary tree using DFS (recursive).
     * 
     * @param root root node of binary tree
     * @return maximum depth of the tree
     */
    public static int maxDepth(TreeNode root) {
        // Base case: empty tree
        if (root == null) {
            return 0;
        }
        
        // Recursively find depth of left and right subtrees
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        // Return maximum of two depths + 1 (current level)
        return Math.max(leftDepth, rightDepth) + 1;
    }

    public static void main(String[] args) {
        // Build test tree:
        //       1
        //      / \
        //     2   3
        //    / \
        //   4   5
        
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        int depth = maxDepth(root);
        System.out.println("Maximum depth: " + depth);  // Output: 3
    }
}
