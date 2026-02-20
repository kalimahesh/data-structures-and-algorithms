package ProblemSolving.tree;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeHeight {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Height in terms of NODES
    public static int heightNodes(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int height = 0;

        while (!queue.isEmpty()) {
            int size = queue.size(); // nodes in current level

            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();

                if (current.left != null) queue.add(current.left);
                if (current.right != null) queue.add(current.right);
            }
            height++; // completed one level
        }
        return height;
    }

    // Height in terms of EDGES
    public static int heightEdges(TreeNode root) {
        if (root == null) return -1;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int height = -1;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();

                if (current.left != null) queue.add(current.left);
                if (current.right != null) queue.add(current.right);
            }
            height++; // completed one level → one edge deeper
        }
        return height;
    }

    public static void main(String[] args) {

        /*
            Tree structure:
                    1
                   / \
                  2   3
                 /
                4
        */

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);

        System.out.println("Height (Nodes) : " + heightNodes(root)); // 3
        System.out.println("Height (Edges) : " + heightEdges(root)); // 2
    }
}
