class Solution {
    List<List<Integer>> res = new ArrayList<>(); 
    public List<List<Integer>> permute(int[] nums) {
        boolean[] visited = new boolean[nums.length]; 
        find(visited,  new ArrayList<>(), nums ); 
        return res; 
    }
    public void find(boolean[] visited, List<Integer> curr, int[] nums){
         if(curr.size() == nums.length){
            List<Integer> list = new ArrayList<>();
            list.addAll(curr); 
            res.add(list); 
         }
         for(int i = 0 ; i < nums.length ; i++){
             if(!visited[i]){
                 visited[i] = true; 
                 curr.add(nums[i]); 
                 find(visited, curr, nums); 
                 curr.remove(curr.size()-1); 
                 visited[i] = false; 
             }
         }
    }
}
