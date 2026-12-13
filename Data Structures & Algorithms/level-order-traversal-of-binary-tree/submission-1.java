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
        List<List<Integer>> result = new ArrayList<>(); 
        Queue<TreeNode> queue = new ArrayDeque<>(); 
        if(root == null){
             return result; 
        }
        queue.offer(root); 
        while(!queue.isEmpty()){
            List<Integer> list = new ArrayList<>();
            int size = queue.size();  
            for(int i = 1; i<=size ; i++ ){
                 TreeNode pop = queue.poll(); 
                 list.add(pop.val); 
                 if(pop.left!=null)
                  queue.offer(pop.left); 
                  if(pop.right!=null)
                   queue.offer(pop.right);   
            }
            result.add(list); 
        }
        return result; 
    }
}
