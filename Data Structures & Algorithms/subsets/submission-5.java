class Solution {
    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> res = new ArrayList<>(); 
       
        subset(res, new ArrayList<Integer>(), nums, 0); 
        return res; 
    }

    public void subset( List<List<Integer>> res, List<Integer> curr ,int [] nums, int i){
         if(i>=nums.length){
           res.add(new ArrayList<>(curr));
            return; 
         }  

         curr.add(nums[i]); 
         subset(res, curr, nums, i+1); 
         curr.remove(curr.size()-1);
         subset(res,curr,nums, i+1); 
          
    } 
}
