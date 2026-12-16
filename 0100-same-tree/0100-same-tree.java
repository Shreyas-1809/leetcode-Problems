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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        

        boolean answer = search(p,q);
        return answer;
    }
    public boolean search(TreeNode p , TreeNode q)
    {
        TreeNode temp1 = p;
        TreeNode temp2 = q;
      if(temp1==null && temp2== null)
      return true;

      if(temp1==null || temp2==null)
      return false;
      if(temp1.val!=temp2.val)
      return false;
        
        if(temp1!=null && temp2!=null)
        {
        if(temp1.val==temp2.val)
        {
            return search(temp1.left , temp2.left) && 
            search(temp1.right , temp2.right);
        }
        }
        return true;

}
}