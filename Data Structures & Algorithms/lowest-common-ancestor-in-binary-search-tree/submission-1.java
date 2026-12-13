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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        
       return find(root, p, q); 

    }

    public TreeNode find(TreeNode root, TreeNode p, TreeNode q){
          if(root == null) {
             return null; 
          }

          if(q.val > root.val && p.val > root.val){
            return  find(root.right, p, q);
          }
          else if(q.val<root.val && p.val < root.val){
           return  find(root.left , p , q); 
          }
          
             return root; 
          
    }
}
