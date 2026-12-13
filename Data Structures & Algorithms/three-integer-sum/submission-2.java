class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
		Arrays.sort(nums);
	System.out.println(	Arrays.toString(nums));
        List<List<Integer>> res = new ArrayList<>(); 
         for(int i = 0 ; i<nums.length ; i++){
        	  if (nums[i] > 0) break;
              if (i > 0 && nums[i] == nums[i - 1]) continue;
             int first = nums[i]; 
             int l = i+1; int r = nums.length-1; 
             while(l<r){
            	 int second = nums[l]; 
                 int third = nums[r]; 
                 int sum =   nums[l] +nums[r] + first ;
                
                 if( sum<0) {
                	  l++; 
                 }
                 else if( sum>0) {
                	 r--; 
                 }
               
                 else {
                     List<Integer> li = new ArrayList<>(); 
                    li.add(first);
                    li.add(second);
                    li.add(third); 
                    res.add(li); 
                    l++ ; r--; 
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                }
                 
             }
         }
         return res; 
    }
}
