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
    public TreeNode invertTree(TreeNode root) {
        Deque<TreeNode> queue =  new ArrayDeque<>(); 
        if(root == null)
         return null; 
        queue.offer(root); 
        while(!queue.isEmpty()){
            TreeNode pop = queue.poll();  
            TreeNode temp = pop.left; 
            pop.left = pop.right; 
            pop.right = temp; 
             if(pop.left!=null){
                 queue.offer(pop.left); 
             }
             if(pop.right!=null){
                 queue.offer(pop.right); 
             }
        }
        return root;
    }
}
