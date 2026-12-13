class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
      List<List<Integer>> res = new ArrayList<>(); 
      Arrays.sort(nums); 
        for(int k = 0 ; k<nums.length-2; k++){
            	while(k<nums.length && k>0 && nums[k-1]==nums[k]) {
	        		 k++;
	        	}
             int l = k+1 ; int r = nums.length-1; 
             while(l<r){
                 int sum = nums[k]+nums[l]+nums[r];
                 if(sum==0){
                     res.add(Arrays.asList(nums[k],nums[l],nums[r]));  
                     l++; 
                     while(l<r && nums[l-1]==nums[l]){
                         l++;  
                     }
                 }
                 else if(sum>0){
                    r--; 
                 }
                 else if(sum<0){
                    l++; 
                 }
             }
        }
        return res; 
    }
}
