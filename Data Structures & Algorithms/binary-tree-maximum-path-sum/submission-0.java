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
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        find(root); 
        return max; 
    }
    public int find(TreeNode root){
         if(root == null){
             return 0; 
        }
        int lh = Math.max(0,find(root.left)); 
        int rh = Math.max(0,find(root.right)); 
        int pathSum = lh + rh + root.val; 
        max =  Math.max(max , pathSum); 
        return  root.val+Math.max(lh, rh); 
    }

}
