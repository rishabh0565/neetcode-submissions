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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>(); 
        if(root == null) return res; 
        Queue<TreeNode> queue = new ArrayDeque<>(); 
        queue.offer(root); 
        while(!queue.isEmpty()){
             int queueSize = queue.size(); 
             List<Integer> level = new ArrayList<>(); 
             for(int i = 0 ; i<queueSize ; i++){

             TreeNode pop = queue.poll(); 
              level.add(pop.val); 
             if(pop.left!=null){
                 queue.offer(pop.left); 
             }
             if(pop.right!=null){
                 queue.offer(pop.right); 
             }

             }
             res.add(level); 

        }

        return res; 
    }
}
