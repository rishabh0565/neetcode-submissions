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
    int preIdx = 0 ; 
    int inIdx = 0; 
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return createBT(preorder , inorder , Integer.MAX_VALUE); 
    }

    public TreeNode createBT(int[]preorder, int[] inorder , int rootVal){
         if(preIdx >= preorder.length) return null; 
         if(inorder[inIdx] == rootVal){
             inIdx++; 
             return null; 
         }
        TreeNode node = new TreeNode(preorder[preIdx++]); 
        node.left = createBT(preorder, inorder, node.val);
        node.right = createBT(preorder,inorder, rootVal);
        return node; 
    }
}
