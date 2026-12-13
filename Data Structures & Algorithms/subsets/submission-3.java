class Solution {
    List<List<Integer>> res = new ArrayList<>(); 
    public List<List<Integer>> subsets(int[] nums) {
        find(nums,0, new ArrayList<>()); 
        return res; 
    }

    public void find(int[] nums, int i, List<Integer> curr){
        if(i == nums.length){
            res.add(new ArrayList<>(curr)); 
            return;
        }
        find(nums, i+1, curr); 
        curr.add(nums[i]); 
        find(nums,i+1, curr); 
        curr.remove(curr.size()-1); 
        
    }
}
