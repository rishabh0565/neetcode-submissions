class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>(); 
        combinationSum(res, new ArrayList<Integer>(),    nums,0, 0, target); 
        return res; 
    }

    public void combinationSum(List<List<Integer>> res, List<Integer> curr, int[] nums, int sum, int i , int target ){
         if(sum>target || i>nums.length-1){
             return; 
         } 
         if(sum == target){
             res.add(new ArrayList<>(curr)); 
             return; 
         } 
         curr.add(nums[i]);
         sum+=nums[i];  
         combinationSum(res, curr, nums, sum, i , target ); 
         sum-=nums[i]; 
         curr.remove(curr.size()-1); 
         combinationSum(res, curr, nums, sum, i+1, target); 
    }
}
