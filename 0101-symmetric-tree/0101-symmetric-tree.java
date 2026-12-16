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
    public boolean isSymmetric(TreeNode root) {
        
        TreeNode temp = root;
        boolean answer = check(temp.left , temp.right);
        return answer;
    }

    public boolean check(TreeNode node1 , TreeNode node2)
    {

        TreeNode temp1 = node1;
        TreeNode temp2 = node2;
         
        
        if(temp1==null && temp2==null)
        return true;
        
        if(temp1 ==null || temp2==null)
        return false;

         

        if(temp1.val!=temp2.val)
        return false;

       

        if(temp1.val==temp2.val)
        {
            return check(temp1.left , temp2.right)&&check(temp1.right , temp2.left);
        }

        return true;
    }
}