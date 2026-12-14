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
    public TreeNode deleteNode(TreeNode root, int key){
        TreeNode temp = root;
        if(temp == null)
        return temp;

        if(key<temp.val)
        {
            temp.left = deleteNode(temp.left , key);
        }
        else if(key> temp.val)
        {
            temp.right = deleteNode(temp.right , key);
        }
        else
        {
            if(temp.left==null)
            {
                TreeNode temp2 = temp.right;
                return temp2;
            }
            if(temp.right == null)
            {
                TreeNode temp2 = temp.left;
                return temp2;
            }
            TreeNode successor = findmin(temp.right);
            temp.val = successor.val;
            temp.right = deleteNode(temp.right , successor.val);
        }
        return temp;
    }

    TreeNode findmin(TreeNode node)
    {
        TreeNode Temp = node;
        if(node!=null)
        {
            while(Temp.left!=null)
            {
                Temp = Temp.left;
            }
        }
        return Temp;
    }
}