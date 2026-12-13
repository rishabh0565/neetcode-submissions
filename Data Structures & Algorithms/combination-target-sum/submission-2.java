class Solution {
    List<List<Integer>> res = new ArrayList<>(); 
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        findSum(nums, target,new ArrayList<>(),new int[]{0},0); 
        return res; 
    }
    public void findSum(int[] nums, int target, List<Integer> ans ,int[] sum, int i){
         
         
        if (sum[0] == target) {
            res.add(new ArrayList<>(ans));
            return;
        }
        if (i >= nums.length || sum[0] > target) {
            return;
        }
         ans.add(nums[i]); 
         sum[0] = sum[0]+ nums[i]; 
         findSum(nums, target, ans,sum,i); 
         ans.remove(ans.size()-1); 
         sum[0] = sum[0]-nums[i]; 
         findSum(nums, target, ans,sum,i+1); 
    }
}
