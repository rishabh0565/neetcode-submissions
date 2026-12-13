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
    int pdx = 0 ; 
    int idx = 0; 
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return createBT(preorder , inorder , Integer.MAX_VALUE); 
    }
    public TreeNode createBT(int[] prelist , int[] inlist, int stopVal){
         if(pdx>=prelist.length) {
             return null; 
         }
         if(inlist[idx] == stopVal){
             idx++ ; 
             return null; 
         }
         TreeNode node = new TreeNode(prelist[pdx++]); 
         node.left = createBT(prelist, inlist, node.val);
         node.right= createBT(prelist,inlist,stopVal);  
         return node; 
    }
}
