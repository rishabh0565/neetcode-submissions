class Solution {
    public int longestConsecutive(int[] nums) {
       HashSet<Integer> set = new HashSet<>(); 
       for(int a : nums){
         set.add(a); 
       }
     int max = 0 ; 
       for(int a : nums){
          if(!set.contains(a-1)){
            int count = 1 ; 
             while(set.contains(a+1)){
               count++;  
               a+=1; 
             }
             max = Math.max(count, max); 
          }

       }
       return max; 
    }
}
