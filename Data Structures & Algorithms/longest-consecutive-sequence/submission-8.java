class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>(); 
        for(int i  =   0 ; i< nums.length ; i++){ 
            set.add(nums[i]); 
        }
        int max = 0 ; 
         for(int i  =   0 ; i< nums.length ; i++){ 
            int count = 0 ;
             if(!set.contains(nums[i]-1)){
                count++; 
                while(set.contains(nums[i]+1)){
                     count++; 
                     nums[i]++; 
                } 
                max = Math.max(max, count);  
             }
         }

         return max; 
    }
}
