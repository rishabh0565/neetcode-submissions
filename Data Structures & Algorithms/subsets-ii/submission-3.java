class Solution {
    List<List<Integer>> res = new ArrayList<>(); 
    List<Integer> curr = new ArrayList<Integer>(); 
    
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums); 
        find(nums, 0); 
        return res; 
    }

    public void find(int[] nums,  int i){
         if(i>nums.length-1){
              res.add(new ArrayList<>(curr)); 
              return; 
         }
         curr.add(nums[i]); 
         find(nums, i+1); 
         curr.remove(curr.size()-1); 
         while(i+1 < nums.length  && nums[i] == nums[i+1]){
             i++; 
         }
         find(nums , i+1);

         
         
    }
}
