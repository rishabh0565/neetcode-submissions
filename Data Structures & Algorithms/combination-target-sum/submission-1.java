class Solution {
    List<List<Integer>>  res = new ArrayList<>(); 
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        find(nums,target,0,0, new ArrayList<>());
        return res;  
    }
    public void find(int[] nums , int target, int sum, int i, List<Integer>curr){
         
             if(target < sum || i>=nums.length){
                return; 
             }
             if(target == sum){
                res.add(new ArrayList<>(curr)); 
                return;
             }
         sum+=nums[i]; 
         curr.add(nums[i]); 
         find(nums,target,sum,i,curr);
         curr.remove(curr.size()-1); 
         sum-=nums[i]; 
         find(nums,target, sum, i+1, curr); 
    }
}
