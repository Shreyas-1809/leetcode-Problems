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

            int preindex = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        if(preorder.length != inorder.length)
        return null;

        TreeNode result = build(preorder , inorder , 0 , inorder.length-1);

        return result;
        

    }

    public TreeNode build(int[] preorder , int[] inorder , int start , int end)
    {
        if(start>end)
        return null;
        
        
        int value = preorder[preindex];

        int mid = 0;
        for(int i = start;i<=end;i++)
        {
            if(value == inorder[i]){
            mid = i;
            break;
        }
        }

        TreeNode root = new TreeNode(inorder[mid]);
        preindex++;

        root.left = build(preorder , inorder , start ,mid-1);
        root.right = build(preorder , inorder , mid+1 , end);
        

        return root;
    }
}
