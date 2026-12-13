class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>(); 
        for(int i = 0 ; i <nums.length ; i++){
             set.add(nums[i]); 
        }
       int longest = 0; 
        for(int i = 0 ; i < nums.length ; i++){
            int l = 0 ; 
            int num = nums[i]; 
             if(!set.contains(num-1)){
                l++; 
                 while(set.contains(num+1)){
                     l++; 
                     num+=1;
                 }  
             }
             longest = Math.max(longest , l) ; 
        }

        return longest; 
    }
}
