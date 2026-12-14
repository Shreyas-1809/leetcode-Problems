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
    List<Integer> l = new ArrayList<>();
    public List<Integer> inorderTraversal(TreeNode root) {

        inorder(root);
        return l;
    }
public void inorder(TreeNode root)
{
    if(root == null)
        {
        return;
        }
    TreeNode temp = root;
    
    inorder(temp.left);

    l.add(temp.val);
    
    inorder(temp.right);
    
}
}