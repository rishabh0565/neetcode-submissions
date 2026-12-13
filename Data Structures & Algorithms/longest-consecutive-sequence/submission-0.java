class Solution {
    public int longestConsecutive(int[] nums) {
          HashSet<Integer> set = new HashSet(); 
          for(Integer in : nums){
set.add(in); 
          }
          int longest = 0 ; 
          for(int i= 0 ; i<nums.length ; i++){
            if(!set.contains(nums[i]-1)){
              int count = 1 ;
              int check  = nums[i] + 1;
                while(set.contains(check++)){
                  
                      count++; 
                } 
                if(longest < count){
                    longest = count; 
                }
            }
          }
          return longest;
    }
}
