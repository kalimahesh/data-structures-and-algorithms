package leetcode;

public class MinDepth {
   public static int Depth(TreeNode1 root){
       if(root==null){
           return 0;
       }
       if(root.left==null && root.right==null){
           return 1;
       }
       if(root.left==null){
          return Depth(root.left)+1;
       }
       if(root.right==null){
           return Depth(root.right)+1;
       }
       int leftDepth = Depth(root.left);
       int rightDepth = Depth(root.right);

       return Math.min(leftDepth, rightDepth) + 1;
   }
    public static void main(String[] args) {

        TreeNode1 root1 = new TreeNode1(3);
        root1.left = new TreeNode1(9);
        root1.right = new TreeNode1(20);
        root1.right.left = new TreeNode1(15);
        root1.right.right = new TreeNode1(7);

        System.out.println(MinDepth.Depth(root1));  // Output: 2

        // Test case 2
        TreeNode1 root2 = new TreeNode1(2);
        root2.right = new TreeNode1(3);
        root2.right.right = new TreeNode1(4);
        root2.right.right.right = new TreeNode1(5);
        root2.right.right.right.right = new TreeNode1(6);

        System.out.println(MinDepth.Depth(root2));  // Output: 5
    }
}
