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
        int postindex = 0;
    public TreeNode buildTree(int[] inorder, int[] postorder) {

        if(inorder.length!= postorder.length)
        return null;

        postindex = postorder.length-1;

        TreeNode result = build(postorder , inorder , 0 , inorder.length-1);
        return result;
        
    }
    public TreeNode build(int[] postorder , int[] inorder , int start , int end)
    {
        if(start>end)
        return null;

        int value = postorder[postindex];
        int mid = 0;

        for(int i =start ;i<=end ; i++)
        {
            if(value == inorder[i]){
            mid = i;
            break;
            }
        }

        TreeNode root = new TreeNode(inorder[mid]);
        postindex--;

        root.right = build(postorder , inorder , mid+1 , end);
        root.left = build(postorder , inorder , start , mid-1);

        return root;
    }
}