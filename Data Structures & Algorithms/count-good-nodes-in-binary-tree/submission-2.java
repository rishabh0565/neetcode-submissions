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
    public int goodNodes(TreeNode root) {      
         
           
           return find(root, root.val);
    }

    public int find (TreeNode root, int  maxValue){
           if(root == null)
            return 0; 
            int res = 0 ; 
            if(root.val>=maxValue) {res = 1; maxValue = root.val; } 
            res += find(root.left ,maxValue ); 
            res += find(root.right,maxValue); 
            return res;
    } 
}

