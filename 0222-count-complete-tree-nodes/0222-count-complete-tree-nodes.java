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
    public int countNodes(TreeNode root) {
    
    if(root ==null)
    return 0;
    

    int left = leftcount(root);
    int right = rightcount(root);

    if(left==right)
    {
        return (int)Math.pow(2,left)-1;
    }
    else
    return 1+countNodes(root.left)+countNodes(root.right);
    }
    
    public int leftcount(TreeNode node)
    {
        int leftcount =0;
        TreeNode temp = node;
        while(temp!=null)
        {
            leftcount++;
            temp = temp.left;
        }
        return leftcount;
    }

    public int rightcount(TreeNode node)
    {
        TreeNode temp = node;
        int rightcount =0;
        while(temp!=null)
        {
            rightcount++;
            temp = temp.right;
        }
        return rightcount;
    }
}