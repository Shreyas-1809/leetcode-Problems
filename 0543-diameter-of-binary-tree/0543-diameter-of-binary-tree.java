/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int diameter = 0;
     
    public int diameterOfBinaryTree(TreeNode root) {

         height(root);
         return diameter;

       }
    public int height(TreeNode root)
    {
        TreeNode temp1 = root;
        if(root ==null)
        return 0;

        int left = height(temp1.left);
        int right = height(temp1.right);

        diameter = Math.max(diameter , left+right);

        return 1+Math.max(left , right);
}
}
