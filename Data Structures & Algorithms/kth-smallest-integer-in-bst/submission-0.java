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
    public int kthSmallest(TreeNode root, int k) {
        int[]  count = new int[]{1} ; int[] result = new int[]{-1} ;  
      find(root , k, count , result); 
      return result[0]; 

    }

    public void find (TreeNode root , int k, int[] count , int[] result ){
         if(root == null){
             return;  
         }
         find(root.left, k, count , result); 
         if(count[0]++ == k) result[0] = root.val; 
         if(result[0]!=-1)
             return; 
         if(result[0] == -1)    
         find(root.right, k, count, result);       
    }
}
